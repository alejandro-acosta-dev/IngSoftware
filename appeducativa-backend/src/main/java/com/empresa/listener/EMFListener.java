package com.empresa.listener;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class EMFListener implements ServletContextListener {

    private EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        
        emf = Persistence.createEntityManagerFactory("empresaPU");
        
        sce.getServletContext().setAttribute("emf", emf);
        System.out.println("EntityManagerFactory inicializado y registrado en ServletContext.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Se cierra cuando la aplicación se detiene
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("EntityManagerFactory cerrado.");
        }
    }
}
