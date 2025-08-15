package com.example.CatalogoLibros.CatalogoLibros.Repository;

import com.example.CatalogoLibros.CatalogoLibros.model.Libros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LibrosRepository extends JpaRepository<Libros,Long> {

    @Query("SELECT l FROM Libros l JOIN l.idiomas i WHERE LOWER(i) LIKE LOWER(CONCAT('%', :idioma, '%'))")
    List<Libros> buscarPorIdioma(@Param("idioma") String idioma);

}
