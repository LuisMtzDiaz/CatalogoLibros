package com.example.CatalogoLibros.CatalogoLibros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)


public record Datos(
        @JsonAlias("results") List<DatosLibros> resultados,
        @JsonAlias("authors") List<DatosAutor> autores
) {

}
