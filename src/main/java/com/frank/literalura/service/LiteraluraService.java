package com.frank.literalura.service;


import com.frank.literalura.model.*;
import com.frank.literalura.repository.AutorRepository;
import com.frank.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiteraluraService {
    private static final String URL_BASE = "https://gutendex.com/books/?search=";

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    private ConsumoAPI consumo = new ConsumoAPI();
    private ConvierteDatos convierteDatos = new ConvierteDatos();

    public Libro buscarLibroPorTitulo(String titulo) {
        String json = consumo.obtenerDatos(URL_BASE + titulo.replace(" ", "+"));
        DatosRespuesta datos = convierteDatos.obtenerDatos(json, DatosRespuesta.class);
        if (datos.resultados().isEmpty()) {
            System.out.println("Libro no encontrado");
            return null;
        }
        DatosLibros datosLibros = datos.resultados().get(0);

        if (libroRepository.findByTituloContainsIgnoreCase(datosLibros.titulo()).isPresent()) {
            System.out.println("El libro ya existe en la base de datos");
            return null;
        }

        DatosAutor datosAutor = datosLibros.autores().get(0);
        Autor autor = autorRepository.findByNombre(datosAutor.nombre())
                .orElseGet(() -> {
                    Autor nuevoAutor = new Autor(datosAutor);
                    return autorRepository.save(nuevoAutor);
                });

        Libro libro = new Libro(datosLibros);
        libro.setAutor(autor);
        return libroRepository.save(libro);
    }
    public List<Libro> listarLibrosRegistrados() {
        return libroRepository.findAll();
    }

    public List<Autor> listarAutoresRegistrados() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosPorAnio(Integer anio) {
        return autorRepository.findAutoresVivosPorAnio(anio);
    }

    public List<Libro> listarLibrosPorIdioma(String idioma) {
        return libroRepository.findByIdioma(idioma);
    }
}
