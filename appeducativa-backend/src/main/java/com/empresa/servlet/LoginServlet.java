package com.empresa.servlet;

import com.empresa.model.Rol;
import com.empresa.model.Usuario;
import com.empresa.service.UsuarioService;
import com.empresa.util.JwtUtil;
import com.empresa.util.PasswordUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final ObjectMapper om = new ObjectMapper();
    private UsuarioService usuarioService;

    @Override
    public void init() {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        usuarioService = new UsuarioService(emf);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String,String> data = om.readValue(req.getInputStream(), Map.class);
        String nombre = data.get("nombre");
        String clave = data.get("clave");

        if (nombre == null || clave == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"nombre y clave requeridos\"}");
            return;
        }

        Usuario u = usuarioService.findByNombre(nombre);
        if (u == null || !PasswordUtil.checkPassword(clave, u.getClave())) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"error\":\"credenciales inválidas\"}");
            return;
        }

        String token = JwtUtil.generateToken(u);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of(
            "token", token,
            "nombre", u.getNombre(),
            "roles", u.getRoles().stream().map(Rol::getNombre).toList(),
            "idUsuario", u.getId()
        ));
    }
}
