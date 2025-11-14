package com.empresa.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.empresa.util.JwtUtil;

@WebFilter("/api/*")
public class JwtFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 👉 Añadir siempre headers CORS
        addCorsHeaders(resp);

        // ⚡ Manejar preflight (OPTIONS)
        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            resp.setStatus(HttpServletResponse.SC_OK);
            return; // no validar token en preflight
        }

        String path = req.getRequestURI();

        // Excluir /app/public/* (no requiere token)
        if (path.startsWith(req.getContextPath() + "/app/public")) {
            chain.doFilter(request, response);
            return;
        }

        // Validar token
        String auth = req.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            sendError(resp, HttpServletResponse.SC_UNAUTHORIZED, "token requerido");
            return;
        }

        String token = auth.substring(7);
        try {
            JwtUtil.validateToken(token);
            String nombre = JwtUtil.getUsernameFromToken(token).orElse(null);
            List<String> roles = JwtUtil.getRolesFromToken(token);

            req.setAttribute("usuarioNombre", nombre);
            req.setAttribute("usuarioRoles", roles);

            // 🔒 Restricciones según ruta
            if (path.startsWith(req.getContextPath() + "/app/admin") && !roles.contains("ADMIN")) {
                sendError(resp, HttpServletResponse.SC_FORBIDDEN, "requiere rol ADMIN");
                return;
            }

            if (path.startsWith(req.getContextPath() + "/app/user") &&
                    !(roles.contains("USER") || roles.contains("ADMIN"))) {
                sendError(resp, HttpServletResponse.SC_FORBIDDEN, "requiere rol USER o ADMIN");
                return;
            }

            chain.doFilter(request, response);

        } catch (io.jsonwebtoken.JwtException e) {
            sendError(resp, HttpServletResponse.SC_UNAUTHORIZED, "token inválido o expirado");
        }
    }

    private void addCorsHeaders(HttpServletResponse resp) {
        resp.setHeader("Access-Control-Allow-Origin", "*");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        resp.setHeader("Access-Control-Max-Age", "3600");
    }

    private void sendError(HttpServletResponse resp, int status, String message) throws IOException {
        resp.setStatus(status);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write("{\"error\":\"" + message + "\"}");
    }
}
