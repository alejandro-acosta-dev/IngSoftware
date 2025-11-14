package com.empresa.service;

import java.util.List;

import com.empresa.Dto.PruebaConUsuarioDto;
import com.empresa.Dto.PruebaDto;
import com.empresa.model.Pruebas;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

public class PruebaService {
    private final EntityManagerFactory emf;

    public PruebaService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public List<PruebaDto> Get10() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Object[]> results = em.createNativeQuery(
                    "SELECT p.id AS id_pregunta, p.enunciado AS pregunta,\r\n" + //
                            "       r.id AS id_respuesta, r.enunciado AS respuesta, r.correcta\r\n" + //
                            "FROM (\r\n" + //
                            "    SELECT id, enunciado\r\n" + //
                            "    FROM preguntas p\r\n" + //
                            "    ORDER BY RAND()\r\n" + //
                            "    LIMIT 10\r\n" + //
                            ") AS p\r\n" + //
                            "JOIN respuestas r ON p.id = r.pregunta_id\r\n" + //
                            "ORDER BY p.id;")
                    .getResultList();

            List<PruebaDto> dtos = new java.util.ArrayList<>();
            for (Object[] row : results) {
                dtos.add(new PruebaDto(
                        (Long) row[0], // id pregunta
                        (String) row[1], // pregunta
                        (Long) row[2], // id respuesta
                        (String) row[3], // respuesta
                        (Boolean) row[4] // es correcta ?
                ));
            }
            return dtos;
        } finally {
            em.close();
        }
    }

    public Pruebas create(Pruebas p) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(p);
            tx.commit();
            return p;
        } catch (Exception ex) {
            if (tx.isActive())
                tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public List<Pruebas> GetByUsuarioId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Object[]> results = em.createNativeQuery("SELECT * FROM pruebas WHERE usuario_id = " + id)
                    .getResultList();

            List<Pruebas> pruebas = new java.util.ArrayList<>();
            for (Object[] row : results) {
                pruebas.add(new Pruebas(
                        (Long) row[0],
                        (String) row[1],
                        (Long) row[2],
                        (Long) row[3]));
            }
            return pruebas;
        } finally {
            em.close();
        }
    }

    /////////////////////////////////////////////////////////////////////

    public List<PruebaConUsuarioDto> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            List<PruebaConUsuarioDto> resultados = em.createNativeQuery(
                    "SELECT p.id, p.fecha_creacion, p.puntaje, p.usuario_id, u.nombre " +
                            "FROM pruebas AS p " +
                            "JOIN Usuarios AS u ON u.id = p.usuario_id",
                    PruebaConUsuarioDto.class).getResultList();

            return resultados;
        } finally {
            em.close(); 
        }
    }

    public Pruebas getById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Pruebas.class, id);
        } finally {
            em.close();
        }
    }

    public Pruebas update(Pruebas p) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Pruebas updated = em.merge(p);
            tx.commit();
            return updated;
        } catch (Exception ex) {
            if (tx.isActive())
                tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public boolean delete(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Pruebas p = em.find(Pruebas.class, id);
            if (p != null) {
                em.remove(p);
                tx.commit();
                return true;
            } else {
                tx.rollback();
                return false;
            }
        } catch (Exception ex) {
            if (tx.isActive())
                tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    ///////////////////////////////////////////////////////////

}
