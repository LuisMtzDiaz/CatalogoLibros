package com.example.CatalogoLibros.CatalogoLibros.Repository;

import com.example.CatalogoLibros.CatalogoLibros.model.Autores;
import com.example.CatalogoLibros.CatalogoLibros.model.Libros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AutoresRepository extends JpaRepository<Autores,Long> {

    @Query("SELECT a FROM Autores a " +
            "WHERE a.fechaDeNacimiento <= :ano " +
            "AND (a.fechaDeMuerte IS NULL OR a.fechaDeMuerte >= :ano)")
    List<Autores> listaDeAutoresVivoEnUnAno(LocalDate ano);

}
