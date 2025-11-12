package com.prueba;

import jakarta.persistence.*;
import java.io.*;

public class EscritorAAA {
    public static void main(String[] args) throws Exception {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("filmoteca");
        EntityManager em = emf.createEntityManager();

        pulsaIntro("AAA: INTRO para Begin + Find");
        em.getTransaction().begin();
        PeliculaEntity pelicula = em.find(PeliculaEntity.class, 10);
        System.out.println("AAA lee: titulo=" + pelicula.getTitulo() + " | version=" + pelicula.getVersion());

        pulsaIntro("AAA: INTRO para Set ''AAA'' + flush");
        pelicula.setTitulo("AAA");
        em.flush();
        System.out.println("AAA asignó (memoria): titulo=" + pelicula.getTitulo() + " | version=" + pelicula.getVersion());

        pulsaIntro("AAA: INTRO para COMMIT");
        em.getTransaction().commit();
        System.out.println("AAA COMMIT. Fin.");

        em.close();
        emf.close();
    }

    private static void pulsaIntro(String msg) throws IOException {
        System.out.println(msg);
        new BufferedReader(new InputStreamReader(System.in)).readLine();
    }
}