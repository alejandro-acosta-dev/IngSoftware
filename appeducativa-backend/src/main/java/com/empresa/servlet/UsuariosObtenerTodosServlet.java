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

@WebServlet("/obtenerUsuarios")
public class UsuariosObtenerTodosServlet extends HttpServlet {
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
         // Obtenemos todos los usuarios
        List<Usuario> usuarios = usuarioService.getAll();

        // Configuramos la respuesta en JSON
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // Convertimos lista de objetos a JSON usando Gson
        //Gson gson = new Gson();
        //String json = gson.toJson(usuarios);

        om.writeValue(resp.getOutputStream(), usuarios);
    }
    

}
