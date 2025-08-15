package com.example.CatalogoLibros.CatalogoLibros.Service;

public interface IConvierteDatos {

    <T> T obtenerDatos(String json, Class<T> clase);
}
