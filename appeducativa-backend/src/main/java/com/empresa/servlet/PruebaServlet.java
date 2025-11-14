package com.empresa.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.empresa.Dto.PruebaDto;
import com.empresa.model.Pruebas;
import com.empresa.service.PruebaService;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/prueba")
public class PruebaServlet extends HttpServlet {
    private final ObjectMapper om = new ObjectMapper();
    private PruebaService pruebaService;

    private EntityManagerFactory emf;

    @Override
    public void init() {
        emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        pruebaService = new PruebaService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();

        List<PruebaDto> dataPrueba = pruebaService.Get10();

        // convertir lista a JSON manualmente (ejemplo simple)
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < dataPrueba.size(); i++) {
            PruebaDto data = dataPrueba.get(i);
            json.append("{")
                    .append("\"id_pregunta\":\"").append(data.getIdPregunta()).append("\",")
                    .append("\"pregunta\":\"").append(data.getPregunta()).append("\",")
                    .append("\"id_respuesta\":\"").append(data.getIdRespuesta()).append("\",")
                    .append("\"respuesta\":\"").append(data.getRespuesta()).append("\",")
                    .append("\"correcta\":\"").append(data.getCorrecta()).append("\"")
                    .append("}");
            if (i < dataPrueba.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        out.print(json.toString());
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Pruebas input = om.readValue(req.getInputStream(), Pruebas.class);

        input.setFechaCreacion(LocalDateTime.now().toString());

        pruebaService.create(input);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.setContentType("application/json");

        om.writeValue(resp.getOutputStream(), Map.of("id", input.getId()));
    }

    /////////////////////////////////////////////////////////////////////////////////////

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Pruebas input = om.readValue(req.getInputStream(), Pruebas.class);
        if (input.getId() == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "El campo 'id' es obligatorio para actualizar"));
            return;
        }

        Pruebas existente = pruebaService.getById(input.getId());
        if (existente == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            om.writeValue(resp.getOutputStream(), Map.of("error", "Prueba no encontrada"));
            return;
        }

        pruebaService.update(input);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of("message", "Prueba actualizada correctamente"));
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "Debe especificar un ID para eliminar"));
            return;
        }

        Long id = Long.parseLong(idParam);
        boolean eliminado = pruebaService.delete(id);
        if (!eliminado) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            om.writeValue(resp.getOutputStream(), Map.of("error", "Prueba no encontrada"));
            return;
        }

        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of("message", "Prueba eliminada correctamente"));
    }
}
