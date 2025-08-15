package com.example.CatalogoLibros.CatalogoLibros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Entity
@Table(name="Autores")
public class Autores {
    @Id //para saber cual es mi id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //para que mi id se puede ir incrementando
    private Long Id;
    @Column(unique = true)// para que un nombre sea unico, en este caso el titulo
    private String nombre;
    private LocalDate  fechaDeNacimiento;
    private LocalDate fechaDeMuerte;
    @ManyToOne
    @JoinColumn(name = "libro_id") // nombre de la columna en la tabla Autores
    private Libros libro;

    public Autores(){

    }



    public Autores(DatosAutor d,Libros libro) {

        this.nombre = d.nombre();
        try{
            this.fechaDeNacimiento = LocalDate.of(d.fechaDeNacimiento(),1,1);
        }catch (DateTimeParseException e){
            this.fechaDeNacimiento = null;
        }
        try{
            this.fechaDeMuerte = LocalDate.of(d.fechaDeMuerte(),1,1);
        } catch (DateTimeParseException e){
            this.fechaDeMuerte = null;
        }
        this.libro=libro;

    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public LocalDate getFechaDeMuerte() {
        return fechaDeMuerte;
    }

    public void setFechaDeMuerte(LocalDate fechaDeMuerte) {
        this.fechaDeMuerte = fechaDeMuerte;
    }

    public Libros getLibro() {
        return libro;
    }

    public void setLibro(Libros libro) {
        this.libro = libro;
    }

    @Override
    public String toString() {
        return "Autor {" +
                "id=" + Id +
                ", nombre='" + nombre + '\'' +
                ", fechaNacimiento=" + (fechaDeNacimiento != null ? fechaDeNacimiento : "Desconocida") +
                ", fechaMuerte=" + (fechaDeMuerte != null ? fechaDeMuerte : "Desconocida") +
                '}';
    }

}
