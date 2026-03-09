package com.example.literalura.principal;

import com.example.literalura.model.Libro;
import com.example.literalura.service.LibroService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private LibroService libroService;

    public Principal(LibroService libroService) {
        this.libroService = libroService;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma

                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosEnAnio();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void buscarLibroPorTitulo() {
        System.out.println("Ingrese el título del libro que desea buscar:");
        var tituloLibro = teclado.nextLine();
        Libro libro = libroService.guardarLibroBuscado(tituloLibro);
        if (libro != null) {
            System.out.println("Libro guardado con éxito:");
            System.out.println(libro);
        }
    }

    private void listarLibrosRegistrados() {
        var libros = libroService.listarLibrosRegistrados();
        libros.forEach(System.out::println);
    }


    private void listarAutoresRegistrados() {
        var autores = libroService.listarAutoresRegistrados();
        autores.forEach(System.out::println);
    }

    private void listarAutoresVivosEnAnio() {
        System.out.println("Ingrese el año para buscar autores vivos:");
        var anio = teclado.nextInt();
        teclado.nextLine();
        var autores = libroService.listarAutoresVivosEnAnio(anio);
        autores.forEach(System.out::println);
    }

    private void listarLibrosPorIdioma() {
        System.out.println("Ingrese el código de idioma (es, en, fr, pt):");
        var idioma = teclado.nextLine();
        var libros = libroService.listarLibrosPorIdioma(idioma);
        libros.forEach(System.out::println);
    }

}