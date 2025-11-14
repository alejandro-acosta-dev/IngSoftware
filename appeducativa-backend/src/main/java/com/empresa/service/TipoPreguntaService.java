package com.empresa.service;

import java.util.List;

import com.empresa.model.TipoPregunta;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

/**
 * Servicio para la gestión de entidades {@link TipoPregunta}.
 * 
 * <p>Esta clase implementa las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * utilizando JPA con {@link EntityManager}, sin usar frameworks adicionales
 * como Spring. Es completamente compatible con proyectos Java EE o Servlets.</p>
 * 
 * <p>Cada método se encarga de abrir y cerrar su propio {@link EntityManager},
 * garantizando la correcta gestión de recursos y transacciones.</p>
 * 
 * @author Alejandro
 * @version 1.0
 */
public class TipoPreguntaService {

    /** Fábrica para crear instancias de {@link EntityManager}. */
    private final EntityManagerFactory emf;

    /**
     * Constructor que recibe la fábrica de entidades JPA.
     * 
     * @param emf la fábrica de {@link EntityManager} usada para la persistencia
     */
    public TipoPreguntaService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    // ============================================================
    // MÉTODOS CRUD
    // ============================================================

    /**
     * Obtiene todas las entidades {@link TipoPregunta} registradas en la base de datos.
     * 
     * @return una lista con todas las preguntas tipo encontradas
     */
    public List<TipoPregunta> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<TipoPregunta> q = em.createQuery("SELECT t FROM TipoPregunta t", TipoPregunta.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca una entidad {@link TipoPregunta} por su identificador.
     * 
     * @param id identificador único de la entidad
     * @return la entidad encontrada o {@code null} si no existe
     */
    public TipoPregunta findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(TipoPregunta.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * Crea una nueva entidad {@link TipoPregunta} en la base de datos.
     * 
     * <p>Este método inicia una transacción, persiste el objeto y la confirma.
     * Si ocurre un error, la transacción se revierte.</p>
     * 
     * @param tipo el objeto {@link TipoPregunta} a persistir
     * @return la entidad creada con su ID generado
     * @throws RuntimeException si ocurre un error durante la persistencia
     */
    public TipoPregunta create(TipoPregunta tipo) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(tipo);
            tx.commit();
            return tipo;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza una entidad {@link TipoPregunta} existente en la base de datos.
     * 
     * <p>Utiliza el método {@link EntityManager#merge(Object)} para sincronizar
     * los cambios del objeto con la base de datos.</p>
     * 
     * @param tipo el objeto {@link TipoPregunta} con los datos actualizados
     * @return la entidad actualizada (objeto gestionado por JPA)
     * @throws RuntimeException si ocurre un error durante la actualización
     */
    public TipoPregunta update(TipoPregunta tipo) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            TipoPregunta merged = em.merge(tipo);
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
     * Elimina una entidad {@link TipoPregunta} según su identificador.
     * 
     * <p>Si la entidad no existe, el método no realiza ninguna acción.</p>
     * 
     * @param id identificador de la entidad a eliminar
     * @throws RuntimeException si ocurre un error durante la eliminación
     */
    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            TipoPregunta t = em.find(TipoPregunta.class, id);
            if (t != null) {
                em.remove(t);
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
