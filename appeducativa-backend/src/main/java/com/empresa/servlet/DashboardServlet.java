package com.empresa.servlet;

import java.io.IOException;
import java.util.List;

import com.empresa.model.Pruebas;
import com.empresa.service.PruebaService;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private final ObjectMapper om = new ObjectMapper();
    private PruebaService pruebaService;
    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        // Crea la fábrica de EntityManager (debe coincidir con tu persistence.xml)
        emf = Persistence.createEntityManagerFactory("empresaPU");

        // Le pasamos la fábrica al service
        this.pruebaService = new PruebaService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"id requerido\"}");
            return;
        }
        List<Pruebas> pruebas = pruebaService.GetByUsuarioId(Long.parseLong(idParam));

        // Configuramos la respuesta en JSON
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // Convertimos lista de objetos a JSON usando Gson
        // Gson gson = new Gson();
        // String json = gson.toJson(usuarios);

        om.writeValue(resp.getOutputStream(), pruebas);
    }
}
