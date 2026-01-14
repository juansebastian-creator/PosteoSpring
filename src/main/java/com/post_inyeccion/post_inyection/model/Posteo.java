package com.post_inyeccion.post_inyection.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "posteos")
public class Posteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPosteo;

    private String titulo;
    private int anio;

    @OneToMany(mappedBy = "posteo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comentario> comments;


    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Posteo(Long idPosteo, String titulo, int anio) {
        this.idPosteo = idPosteo;
        this.titulo = titulo;
        this.anio = anio;
    }

    public Long getIdPosteo() {
        return idPosteo;
    }

    public void setIdPosteo(Long idPosteo) {
        this.idPosteo = idPosteo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public List<Comentario> getComments() {
        return comments;
    }

    public void setComments(List<Comentario> comments) {
        this.comments = comments;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}

