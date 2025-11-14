package com.empresa.servlet;

import com.empresa.model.Usuario;
import com.empresa.service.UsuarioService;
import com.empresa.util.PasswordUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {
    private final ObjectMapper om = new ObjectMapper();
    private UsuarioService usuarioService;

    @Override
    public void init() {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        usuarioService = new UsuarioService(emf);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario input = om.readValue(req.getInputStream(), Usuario.class);

        if (input.getNombre() == null || input.getClave() == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"nombre y clave requeridos\"}");
            return;
        }

        if (usuarioService.findByNombre(input.getNombre()) != null) {
            resp.setStatus(HttpServletResponse.SC_CONFLICT);
            resp.getWriter().write("{\"error\":\"usuario ya existe\"}");
            return;
        }

        // hash
        String hashed = PasswordUtil.hashPassword(input.getClave());
        input.setClave(hashed);
        input.setActivo(true);

        // Normalizar roles después de deserializar
        if (input.getRoles() != null) {
            input.getRoles().forEach(r -> r.setUsuario(input));
        }
        usuarioService.create(input);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.setContentType("application/json");
        // no devolver la contraseña, el campo ya está WRITE_ONLY; devolvemos usuario básico
        om.writeValue(resp.getOutputStream(), Map.of("nombre", input.getNombre(), "id", input.getId()));
    }
}