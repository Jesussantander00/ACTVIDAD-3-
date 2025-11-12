package com.prueba;

import jakarta.persistence.*;

@Entity
@Table(name = "pelicula")
public class PeliculaEntity {

    @Id
    private Integer id;

    @Column(nullable=false)
    private String titulo;

    @Version
    private Integer version;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }
}