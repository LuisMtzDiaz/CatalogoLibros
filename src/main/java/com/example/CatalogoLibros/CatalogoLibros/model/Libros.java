package com.example.CatalogoLibros.CatalogoLibros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Libros")
public class Libros {
    @Id //para saber cual es mi id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //para que mi id se puede ir incrementando
    private Long Id;
    @Column(unique = true)// para que un nombre sea unico, en este caso el titulo
   private String titulo;
    //@Transient
    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Autores> autores;
    //private String idiomas;
    @ElementCollection
    private List<String> idiomas;
    private Double numeroDeDescargas;


    public Libros(){

    }

    // Constructor que recibe tu DTO
    public Libros(DatosLibros datos) {
        this.titulo = datos.titulo();
        this.idiomas = datos.idiomas();
        this.numeroDeDescargas = datos.numeroDeDescargas();

        // Convertir lista de autores DTO → entidad
        this.autores = datos.autor().stream()
                .map(a -> new Autores(a, this)) // aquí creamos autores con referencia al libro
                .toList();
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<Autores> getAutor() {
        return autores;
    }

    public void setAutor(List<Autores> autor) {
        this.autores = autor;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public Double getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(Double numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }


    @Override
    public String toString() {
        return "Libro: " + titulo + ", Idiomas: " + idiomas + ", Descargas: " + numeroDeDescargas;
    }

}
