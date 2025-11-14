package com.empresa.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Comparator;
import java.util.List;

import com.empresa.Dto.LogDto;
import com.empresa.Dto.PruebaConUsuarioDto;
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

@WebServlet("/dashboardListAdmin")
public class DashboardListAdminServlet extends HttpServlet {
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
        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();

        List<PruebaConUsuarioDto> pruebas = pruebaService.getAll();

        pruebas.sort(Comparator.comparing(PruebaConUsuarioDto::getFechaCreacion));

        // convertir lista a JSON manualmente (ejemplo simple)
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < pruebas.size(); i++) {
            PruebaConUsuarioDto prueba = pruebas.get(i);
            json.append("{")
                    .append("\"id\":\"").append(prueba.getId()).append("\",")
                    .append("\"fechaCreacion\":\"").append(prueba.getFechaCreacion()).append("\",")
                    .append("\"puntaje\":\"").append(prueba.getPuntaje()).append("\",")
                    .append("\"usuarioId\":\"").append(prueba.getUsuarioId()).append("\",")
                    .append("\"nombre\":\"").append(prueba.getNombre()).append("\"")
                    .append("}");
            if (i < pruebas.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        out.print(json.toString());
        out.flush();
    }
}
