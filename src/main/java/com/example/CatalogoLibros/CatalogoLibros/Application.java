package com.example.CatalogoLibros.CatalogoLibros;

import com.example.CatalogoLibros.CatalogoLibros.Principal.Principal;
import com.example.CatalogoLibros.CatalogoLibros.Repository.AutoresRepository;
import com.example.CatalogoLibros.CatalogoLibros.Repository.LibrosRepository;
import com.example.CatalogoLibros.CatalogoLibros.model.Libros;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	@Autowired
	private AutoresRepository autoresRepositorio;

	@Autowired
	private LibrosRepository repository;
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal=new Principal(repository,autoresRepositorio);
		principal.muestreElMenu();

	}
}
