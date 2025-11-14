package com.empresa.service;

import java.util.List;

import com.empresa.model.Preguntas;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

/**
 * Servicio encargado de la gestión de entidades {@link Preguntas}.
 * 
 * <p>Implementa las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * utilizando JPA con {@link EntityManager}. Esta clase no depende de
 * frameworks externos, por lo que es ideal para aplicaciones basadas
 * en Servlets o Java EE puro.</p>
 * 
 * <p>Cada operación abre su propio {@link EntityManager} y controla
 * manualmente las transacciones mediante {@link EntityTransaction}.</p>
 * 
 * @author Alejandro
 * @version 1.0
 */
public class PreguntasService {

    /** Fábrica para crear instancias de {@link EntityManager}. */
    private final EntityManagerFactory emf;

    /**
     * Constructor que inicializa el servicio con una fábrica de entidades.
     * 
     * @param emf la fábrica de {@link EntityManager} utilizada para la persistencia
     */
    public PreguntasService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    // ============================================================
    // MÉTODOS CRUD
    // ============================================================

    /**
     * Obtiene todas las preguntas registradas en la base de datos.
     * 
     * @return una lista con todas las entidades {@link Preguntas}
     */
    public List<Preguntas> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Preguntas> q = em.createQuery("SELECT p FROM Preguntas p", Preguntas.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca una pregunta por su identificador único.
     * 
     * @param id identificador de la pregunta
     * @return la entidad {@link Preguntas} encontrada o {@code null} si no existe
     */
    public Preguntas findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Preguntas.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * Crea una nueva entidad {@link Preguntas} en la base de datos.
     * 
     * <p>Inicia una transacción, persiste el objeto y la confirma.
     * En caso de error, revierte la transacción.</p>
     * 
     * @param pregunta la entidad {@link Preguntas} a registrar
     * @return la entidad creada con su ID generado
     * @throws RuntimeException si ocurre un error durante la persistencia
     */
    public Preguntas create(Preguntas pregunta) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(pregunta);
            tx.commit();
            return pregunta;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza una entidad {@link Preguntas} existente.
     * 
     * <p>Utiliza el método {@link EntityManager#merge(Object)} para aplicar los
     * cambios sobre la entidad gestionada por JPA.</p>
     * 
     * @param pregunta la entidad {@link Preguntas} con los nuevos valores
     * @return la entidad actualizada gestionada por el contexto de persistencia
     * @throws RuntimeException si ocurre un error durante la actualización
     */
    public Preguntas update(Preguntas pregunta) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Preguntas merged = em.merge(pregunta);
            tx.commit();
            return merged;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /**
     * Elimina una entidad {@link Preguntas} según su identificador.
     * 
     * <p>Si la pregunta no existe, no se realiza ninguna acción.</p>
     * 
     * @param id identificador de la pregunta a eliminar
     * @throws RuntimeException si ocurre un error durante la eliminación
     */
    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Preguntas p = em.find(Preguntas.class, id);
            if (p != null) {
                em.remove(p);
            }
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
