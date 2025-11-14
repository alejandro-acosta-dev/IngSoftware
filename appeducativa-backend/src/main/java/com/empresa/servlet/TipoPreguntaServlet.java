package com.empresa.servlet;

import com.empresa.model.TipoPregunta;
import com.empresa.service.TipoPreguntaService;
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
 * Servlet que expone una API REST para gestionar entidades {@link TipoPregunta}.
 *
 * <p>Soporta las operaciones básicas del CRUD:
 * <ul>
 *     <li>GET → Obtener todas o una por ID</li>
 *     <li>POST → Crear una nueva tipo de pregunta</li>
 *     <li>PUT → Actualizar una existente</li>
 *     <li>DELETE → Eliminar por ID</li>
 * </ul>
 *
 * <p>Las respuestas se devuelven en formato JSON utilizando {@link ObjectMapper}.</p>
 *
 * <p>Ruta base: <strong>/api/tipo-pregunta</strong></p>
 *
 * @author Alejandro
 * @version 1.0
 */
@WebServlet("/api/tipo-pregunta")
public class TipoPreguntaServlet extends HttpServlet {

    /** Mapper para convertir objetos Java ↔ JSON. */
    private final ObjectMapper om = new ObjectMapper();

    /** Servicio encargado de la lógica CRUD de {@link TipoPregunta}. */
    private TipoPreguntaService tipoPreguntaService;

    /** Fábrica de {@link jakarta.persistence.EntityManager}. */
    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        // Inicializamos la fábrica de entidades (nombre debe coincidir con persistence.xml)
        emf = Persistence.createEntityManagerFactory("empresaPU");
        tipoPreguntaService = new TipoPreguntaService(emf);
    }

    // ============================================================
    // MÉTODOS CRUD EXPUESTOS COMO ENDPOINTS
    // ============================================================

    /**
     * Maneja peticiones GET para obtener una o varias entidades.
     *
     * <p>Si se recibe un parámetro "id", devuelve un solo registro;
     * de lo contrario, devuelve la lista completa.</p>
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String idParam = req.getParameter("id");

        if (idParam != null) {
            // Buscar por ID
            try {
                Long id = Long.parseLong(idParam);
                TipoPregunta tipo = tipoPreguntaService.findById(id);

                if (tipo == null) {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    om.writeValue(resp.getOutputStream(), Map.of("error", "TipoPregunta no encontrada"));
                    return;
                }

                om.writeValue(resp.getOutputStream(), tipo);
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                om.writeValue(resp.getOutputStream(), Map.of("error", "ID inválido"));
            }
        } else {
            // Obtener todos
            List<TipoPregunta> tipos = tipoPreguntaService.getAll();
            om.writeValue(resp.getOutputStream(), tipos);
        }
    }

    /**
     * Maneja peticiones POST para crear una nueva {@link TipoPregunta}.
     *
     * <p>El cuerpo debe incluir el campo "nombre" o "descripcion"
     * (según tu modelo).</p>
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        TipoPregunta input = om.readValue(req.getInputStream(), TipoPregunta.class);

        if (input.getNombre() == null || input.getNombre().trim().isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "El campo 'nombre' es obligatorio"));
            return;
        }

        TipoPregunta creada = tipoPreguntaService.create(input);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.setContentType("application/json");
        om.writeValue(resp.getOutputStream(), Map.of(
                "message", "Tipo de pregunta creada exitosamente",
                "id", creada.getId()
        ));
    }

    /**
     * Maneja peticiones PUT para actualizar una {@link TipoPregunta} existente.
     *
     * <p>Se requiere un JSON con el campo <strong>id</strong> y los
     * campos que se desean modificar.</p>
     */
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        TipoPregunta input = om.readValue(req.getInputStream(), TipoPregunta.class);

        if (input.getId() == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            om.writeValue(resp.getOutputStream(), Map.of("error", "El campo 'id' es obligatorio"));
            return;
        }

        TipoPregunta existente = tipoPreguntaService.findById(input.getId());
        if (existente == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            om.writeValue(resp.getOutputStream(), Map.of("error", "TipoPregunta no encontrada"));
            return;
        }

        // Actualizamos solo los campos enviados
        if (input.getNombre() != null) existente.setNombre(input.getNombre());

        tipoPreguntaService.update(existente);

        resp.setStatus(HttpServletResponse.SC_OK);
        om.writeValue(resp.getOutputStream(), Map.of(
                "message", "Tipo de pregunta actualizada",
                "id", existente.getId()
        ));
    }

    /**
     * Maneja peticiones DELETE para eliminar una {@link TipoPregunta} por ID.
     *
     * <p>Debe enviarse un parámetro de consulta: <strong>?id=1</strong></p>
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
            TipoPregunta existente = tipoPreguntaService.findById(id);

            if (existente == null) {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                om.writeValue(resp.getOutputStream(), Map.of("error", "TipoPregunta no encontrada"));
                return;
            }

            tipoPreguntaService.delete(id);

            resp.setStatus(HttpServletResponse.SC_OK);
            om.writeValue(resp.getOutputStream(), Map.of(
                    "message", "Tipo de pregunta eliminada",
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
