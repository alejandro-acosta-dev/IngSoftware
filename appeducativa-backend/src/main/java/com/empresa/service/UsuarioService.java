package com.empresa.service;

import java.util.List;

import com.empresa.model.Usuario;

import jakarta.persistence.*;

public class UsuarioService {
    private final EntityManagerFactory emf;

    public UsuarioService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Usuario findByNombre(String nombre) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Usuario> q = em.createQuery("SELECT u FROM Usuario u WHERE u.nombre = :n", Usuario.class);
            q.setParameter("n", nombre);
            return q.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    public List<Usuario> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Usuario> q = em.createQuery("SELECT u FROM Usuario u", Usuario.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Usuario create(Usuario u) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(u);
            tx.commit();
            return u;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
    
    ///////////////////////////////////////////////////
    
    public Usuario findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Usuario.class, id);
        } finally {
            em.close();
        }
    }

    public Usuario update(Usuario u) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Usuario merged = em.merge(u); // merge devuelve la entidad actualizada
            tx.commit();
            return merged;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Usuario u = em.find(Usuario.class, id);
            if (u != null) {
                em.remove(u);
            }
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /////////////////////////////////////////////////////
}