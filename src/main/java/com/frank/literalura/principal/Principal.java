package com.frank.literalura.principal;

import com.frank.literalura.service.ConsumoAPI;
import com.frank.literalura.service.LiteraluraService;

import java.util.Scanner;

public class Principal {
    private Scanner in = new Scanner(System.in);
    private LiteraluraService servicio;

    public Principal(LiteraluraService servicio) {
        this.servicio = servicio;
    }

    public void muestraMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ========== LiterAlura ==========
                    1. Buscar libro por título
                    2. Listar libros registrados
                    3. Listar autores registrados
                    4. Listar autores vivos en un determinado año
                    5. Listar libros por idioma
                    
                    0. Salir
                    ================================
                    """;
            System.out.println(menu);

            try {
                opcion = Integer.parseInt(in.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción no válida, ingrese un número.");
                continue;
            }

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosPorAnio();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("Saliendo de LiterAlura...");
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    private void buscarLibroPorTitulo() {
        System.out.println("Escribe el título del libro que deseas buscar: ");
        var titulo = in.nextLine();
        var libro = servicio.buscarLibroPorTitulo(titulo);
        if (libro != null) {
            System.out.println("\n*** Libro encontrado ***");
            System.out.println(libro);
        }
    }

    private void listarLibrosRegistrados() {
        var libros = servicio.listarLibrosRegistrados();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados aún.");
            return;
        }
        System.out.println("\n*** Libros Registrados ***");
        libros.forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        var autores = servicio.listarAutoresRegistrados();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados aún.");
            return;
        }
        System.out.println("\n*** Autores Registrados ***");
        autores.forEach(System.out::println);
    }

    private void listarAutoresVivosPorAnio() {
        System.out.println("Ingresa el año para buscar autores vivos: ");
        try {
            var anio = Integer.parseInt(in.nextLine());
            var autores = servicio.listarAutoresVivosPorAnio(anio);
            if (autores.isEmpty()) {
                System.out.println("No se encontraron autores vivos en el año " + anio);
                return;
            }
            System.out.println("\n*** Autores vivos en " + anio + " ***");
            autores.forEach(System.out::println);
        } catch (NumberFormatException e) {
            System.out.println("Por favor ingresa un año válido.");
        }
    }

    private void listarLibrosPorIdioma() {
        var menuIdiomas = """
                Selecciona el idioma:
                es - Español
                en - Inglés
                fr - Francés
                pt - Portugués
                """;
        System.out.println(menuIdiomas);
        var idioma = in.nextLine();
        var libros = servicio.listarLibrosPorIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros en ese idioma.");
            return;
        }
        System.out.println("\n*** Libros en idioma: " + idioma + " ***");
        libros.forEach(System.out::println);
    }


}
