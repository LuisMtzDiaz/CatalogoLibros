package com.example.CatalogoLibros.CatalogoLibros.Principal;

import com.example.CatalogoLibros.CatalogoLibros.Repository.AutoresRepository;
import com.example.CatalogoLibros.CatalogoLibros.Repository.LibrosRepository;
import com.example.CatalogoLibros.CatalogoLibros.Service.ConsumoAPI;
import com.example.CatalogoLibros.CatalogoLibros.Service.ConvierteDatos;
import com.example.CatalogoLibros.CatalogoLibros.model.Autores;
import com.example.CatalogoLibros.CatalogoLibros.model.Datos;
import com.example.CatalogoLibros.CatalogoLibros.model.DatosLibros;
import com.example.CatalogoLibros.CatalogoLibros.model.Libros;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {

    private static final String URL_BASE ="https://gutendex.com/books/" ;
    private ConsumoAPI consumoAPI= new ConsumoAPI();
    private ConvierteDatos conversor= new ConvierteDatos();

    private Scanner teclado = new Scanner(System.in);

    private LibrosRepository repositorio;
    private AutoresRepository Autoresrepositorio;
    List<Libros> Libross;
    List<Autores> Autoress;

    public Principal(LibrosRepository repository, AutoresRepository Aurepository) {
        this.repositorio=repository;
        this.Autoresrepositorio=Aurepository;
    }

    public void muestreElMenu() {
        var json = consumoAPI.obtenerDatos(URL_BASE);
        System.out.println(json);

        var datos = conversor.obtenerDatos(json, Datos.class);
        System.out.println(datos);



        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    1 - Buscar libros por titulo 
                    2 - Buscar libros registrados
                    3 - Buscar autores registrados
                    4 - Buscar autores vivos en un determinado ano
                    5 - Listar libros por idioma
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:

                    //Busqueda de libros por nombre
                    System.out.println("Ingrese el nombre del libro que sea buscar: ");
                    var tituloLibro = teclado.nextLine();

                    json = consumoAPI.obtenerDatos(URL_BASE + "?search="+ tituloLibro.replace(" ","+"));
                    var datosBusqueda = conversor.obtenerDatos(json, Datos.class);
                    Optional<DatosLibros> libroBuscado= datosBusqueda.resultados().stream()
                            .filter(l->l.titulo().toUpperCase().contains(tituloLibro.toUpperCase()))
                            .findFirst();

                    if(libroBuscado.isPresent()){
                        System.out.println("Libro Encontrado");
                        System.out.println(libroBuscado.get());
                        Libros libro = new Libros(libroBuscado.get());
                        repositorio.save(libro);
                    }else{
                        System.out.println("Libro no encontrado.");
                    }
                    break;
                case 2:

                    MostrarLibrosRegistrados();
                    break;

                case 3:

                    MostrarAutoresRegistrados();
                    break;
                case 4:
                    listaDeAutoresVivoEnUnAno();

                    break;
                case 5:
                    listaLibrosIdioma();

                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void listaLibrosIdioma() {
        System.out.println("Ingresa el idioma para Buscar los libros: ");
        String idioma = teclado.nextLine();

        List<Libros> librosIdioma = repositorio.buscarPorIdioma(idioma);
        librosIdioma.forEach(System.out::println);

    }

    private void listaDeAutoresVivoEnUnAno() {
        System.out.println("Ingrese el año que desea buscar: ");
        int ano = teclado.nextInt();
        LocalDate fecha = LocalDate.of(ano,1,1);

        List<Autores> filtroAutoresVivosAno = Autoresrepositorio.listaDeAutoresVivoEnUnAno(fecha);

        if (filtroAutoresVivosAno.isEmpty()) {
            System.out.println("No se encontraron autores vivos en el año " + ano);
        } else {
            filtroAutoresVivosAno.forEach(System.out::println);
        }
    }


    private void MostrarAutoresRegistrados() {

        Autoress= Autoresrepositorio.findAll();

        Autoress.stream()
                .forEach(System.out::println);
    }

    private void MostrarLibrosRegistrados() {
        Libross= repositorio.findAll();

        Libross.stream()
                .forEach(System.out::println);

    }


}
