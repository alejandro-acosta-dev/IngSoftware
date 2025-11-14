package com.empresa.servlet;

import com.empresa.model.Usuario;
import com.empresa.service.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.*;

@WebServlet("/api/usuario")
public class UsuarioServlet extends HttpServlet {
    private final ObjectMapper om = new ObjectMapper();
    private UsuarioService usuarioService;
    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        // Crea la fábrica de EntityManager (debe coincidir con tu persistence.xml)
        emf = Persistence.createEntityManagerFactory("empresaPU");

        // Le pasamos la fábrica al service
        this.usuarioService = new UsuarioService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nombre = (String) req.getAttribute("usuarioNombre");
        List<String> roles = (List<String>) req.getAttribute("usuarioRoles");

        if (nombre == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"error\":\"usuario no autenticado\"}");
            return;
        }

        Map<String,Object> data = new HashMap<>();
        data.put("nombre", nombre);
        data.put("roles", roles);

        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), data);
    }

    ////////////////////////////////////////////////
    
     // --- ACTUALIZAR USUARIO (solo admin) ---
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<String> roles = (List<String>) req.getAttribute("usuarioRoles");

        if (roles == null || !roles.contains("ADMIN")) {
            resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
            resp.getWriter().write("{\"error\":\"solo los administradores pueden actualizar usuarios\"}");
            return;
        }

        Usuario input = om.readValue(req.getInputStream(), Usuario.class);

        Usuario existente = usuarioService.findById(input.getId());
        if (existente == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"usuario no encontrado\"}");
            return;
        }

        existente.setActivo(input.isActivo());

        usuarioService.update(existente);

        resp.setStatus(HttpServletResponse.SC_OK);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of(
                "message", "usuario actualizado",
                "id", existente.getId()
        ));
    }

    // --- ELIMINAR USUARIO (solo admin) ---
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<String> roles = (List<String>) req.getAttribute("usuarioRoles");

        if (roles == null || !roles.contains("ADMIN")) {
            resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
            resp.getWriter().write("{\"error\":\"solo los administradores pueden eliminar usuarios\"}");
            return;
        }

        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"id requerido para eliminar\"}");
            return;
        }

        Long id;
        try {
            id = Long.parseLong(idParam);
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"id inválido\"}");
            return;
        }

        Usuario existente = usuarioService.findById(id);
        if (existente == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"usuario no encontrado\"}");
            return;
        }

        existente.setActivo(false);
        usuarioService.update(existente);

        resp.setStatus(HttpServletResponse.SC_OK);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of(
                "message", "usuario eliminado",
                "id", id
        ));
    }
    

}
