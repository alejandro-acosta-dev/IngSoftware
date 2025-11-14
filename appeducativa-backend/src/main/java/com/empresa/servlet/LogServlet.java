package com.empresa.servlet;

import com.empresa.Dto.LogDto;
import com.empresa.model.Log;
import com.empresa.service.LogService;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@WebServlet("/log")
public class LogServlet extends HttpServlet {
    private final ObjectMapper om = new ObjectMapper();
    private LogService logService;

    private EntityManagerFactory emf;

    @Override
    public void init() {
        emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        logService = new LogService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();

        List<LogDto> logs = logService.getAll();

        logs.sort(Comparator.comparing(LogDto::getFecha));

        // convertir lista a JSON manualmente (ejemplo simple)
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < logs.size(); i++) {
            LogDto log = logs.get(i);
            json.append("{")
                    .append("\"descripcion\":\"").append(log.getDescripcion()).append("\",")
                    .append("\"fecha\":\"").append(log.getFecha()).append("\",")
                    .append("\"nombre\":\"").append(log.getNombre()).append("\"")
                    .append("}");
            if (i < logs.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        out.print(json.toString());
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Log input = om.readValue(req.getInputStream(), Log.class);

        input.setfecha(LocalDateTime.now().toString());

        logService.create(input);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of("descripcion", input.getDescripcion(), "id", input.getId()));
    }
}