package com.empresa.servlet;

import com.empresa.model.Preguntas;
import com.empresa.service.PreguntasService;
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

/**
 * Servlet que expone una API REST para gestionar entidades {@link Preguntas}.
 *
 * <p>Proporciona las operaciones CRUD básicas:
 * <ul>
 *     <li>GET → Obtener todas o una por ID</li>
 *     <li>POST → Crear una nueva pregunta</li>
 *     <li>PUT → Actualizar una pregunta existente</li>
 *     <li>DELETE → Eliminar una pregunta por ID</li>
 * </ul>
 *
 * <p>Las respuestas se devuelven en formato JSON utilizando {@link ObjectMapper}.</p>
 *
 * <p>Ruta base: <strong>/api/pregunta</strong></p>
 *
 * @author Alejandro
 * @version 1.0
 */
@WebServlet("/api/pregunta")
public class PreguntasServlet extends HttpServlet {

    /** Mapper JSON para serializar y deserializar objetos. */
    private final ObjectMapper om = new ObjectMapper();

    /** Servicio que maneja la lógica CRUD de {@link Preguntas}. */
    private PreguntasService preguntasService;

    /** Fábrica de {@link jakarta.persistence.EntityManager}. */
    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        // Inicializa la fábrica de entidades (nombre debe coincidir con persistence.xml)
        emf = Persistence.createEntityManagerFactory("empresaPU");
        preguntasService = new PreguntasService(emf);
    }

    // ============================================================
    // MÉTODOS CRUD EXPUESTOS COMO ENDPOINTS
    // ============================================================

    /**
     * Maneja peticiones GET para obtener una o varias preguntas.
     *
     * <p>Si se pasa el parámetro "id", devuelve una sola; de lo contrario, devuelve todas.</p>
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String idParam = req.getParameter("id");

        if (idParam != null) {
            try {
                Long id = Long.parseLong(idParam);
                Preguntas pregunta = preguntasService.findById(id);

                if (pregunta == null) {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    om.writeValue(resp.getOutputStream(), Map.of("error", "Pregunta no encontrada"));
                    return;
                }

                om.writeValue(resp.getOutputStream(), pregunta);
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                om.writeValue(resp.getOutputStream(), Map.of("error", "ID inválido"));
            }
        } else {
            List<Preguntas> preguntas = preguntasService.getAll();
            om.writeValue(resp.getOutputStream(), preguntas);
        }
    }

    /**
     * Maneja peticiones POST para crear una nueva {@link Preguntas}.
     *
     * <p>El cuerpo debe incluir los campos necesarios, por ejemplo:</p>
     * <pre>
     * {
     *   "enunciado": "¿Qué es una función?",
     *   "tipoPregunta": 1
     * }
     * </pre>
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Preguntas input = om.readValue(req.getInputStream(), Preguntas.class);

        if (input.getEnunciado() == null || input.getEnunciado().trim().isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "El campo 'enunciado' es obligatorio"));
            return;
        }

        Preguntas creada = preguntasService.create(input);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of(
                "message", "Pregunta creada exitosamente",
                "id", creada.getId()
        ));
    }

    /**
     * Maneja peticiones PUT para actualizar una {@link Preguntas}.
     *
     * <p>Debe enviarse un JSON con el campo <strong>id</strong> y los valores a actualizar.</p>
     */
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Preguntas input = om.readValue(req.getInputStream(), Preguntas.class);

        if (input.getId() == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "El campo 'id' es obligatorio"));
            return;
        }

        Preguntas existente = preguntasService.findById(input.getId());
        if (existente == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            om.writeValue(resp.getOutputStream(), Map.of("error", "Pregunta no encontrada"));
            return;
        }

        // Solo actualizamos los campos enviados
        if (input.getEnunciado() != null) existente.setEnunciado(input.getEnunciado());
        if (input.getTipoPregunta() != null) existente.setTipoPregunta(input.getTipoPregunta());

        preguntasService.update(existente);

        resp.setStatus(HttpServletResponse.SC_OK);
        om.writeValue(resp.getOutputStream(), Map.of(
                "message", "Pregunta actualizada correctamente",
                "id", existente.getId()
        ));
    }

    /**
     * Maneja peticiones DELETE para eliminar una {@link Preguntas}.
     *
     * <p>Debe incluirse el parámetro de consulta <strong>?id=1</strong>.</p>
     */
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");

        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "El parámetro 'id' es obligatorio"));
            return;
        }

        try {
            Long id = Long.parseLong(idParam);
            Preguntas existente = preguntasService.findById(id);

            if (existente == null) {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                om.writeValue(resp.getOutputStream(), Map.of("error", "Pregunta no encontrada"));
                return;
            }

            preguntasService.delete(id);

            resp.setStatus(HttpServletResponse.SC_OK);
            om.writeValue(resp.getOutputStream(), Map.of(
                    "message", "Pregunta eliminada correctamente",
                    "id", id
            ));
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "ID inválido"));
        }
    }

    @Override
    public void destroy() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
