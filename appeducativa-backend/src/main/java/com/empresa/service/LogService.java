package com.empresa.service;

import java.util.List;

import com.empresa.Dto.LogDto;
import com.empresa.model.Log;
import jakarta.persistence.*;

public class LogService {
    private final EntityManagerFactory emf;

    public LogService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public List<LogDto> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Object[]> results = em.createNativeQuery(
                    "SELECT l.descripcion, l.fecha, u.nombre " +
                            "FROM logs l " +
                            "INNER JOIN usuarios u ON u.id = l.usuario_id")
                    .getResultList();

            List<LogDto> dtos = new java.util.ArrayList<>();
            for (Object[] row : results) {
                dtos.add(new LogDto(
                        (String) row[0], // descripcion
                        (String) row[1], // fecha
                        (String) row[2] // nombre
                ));
            }
            return dtos;
        } finally {
            em.close();
        }
    }

    public Log create(Log l) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(l);
            tx.commit();
            return l;
        } catch (Exception ex) {
            if (tx.isActive())
                tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}