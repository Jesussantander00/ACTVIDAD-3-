package com.prueba;

import jakarta.persistence.*;
import java.io.*;

public class EscritorBBB {
    public static void main(String[] args) throws Exception {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("filmoteca");
        EntityManager em = emf.createEntityManager();

        pulsaIntro("BBB: INTRO para Begin + Find");
        em.getTransaction().begin();
        PeliculaEntity pelicula = em.find(PeliculaEntity.class, 10);
        System.out.println("BBB lee: titulo=" + pelicula.getTitulo() + " | version=" + pelicula.getVersion());

        pulsaIntro("BBB: INTRO para Set ''BBB'' + flush");
        pelicula.setTitulo("BBB");
        em.flush();
        System.out.println("BBB asignó (memoria): titulo=" + pelicula.getTitulo() + " | version=" + pelicula.getVersion());

        try {
            pulsaIntro("BBB: INTRO para COMMIT");
            em.getTransaction().commit();
            System.out.println("BBB COMMIT OK.");
        } catch (RollbackException e) {
            System.out.println("BBB FALLÓ COMMIT (OptimisticLock probable): " + e.getMessage());
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
        }

        em.close();
        emf.close();
    }

    private static void pulsaIntro(String msg) throws IOException {
        System.out.println(msg);
        new BufferedReader(new InputStreamReader(System.in)).readLine();
    }
}