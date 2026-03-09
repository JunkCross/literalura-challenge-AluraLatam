package com.example.literalura.service;

import com.example.literalura.dto.Datos;
import com.example.literalura.dto.DatosLibro;
import com.example.literalura.model.Autor;
import com.example.literalura.model.Libro;
import com.example.literalura.repository.AutorRepository;
import com.example.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LibroService {

    private final String URL_BASE = "https://gutendex.com/books/";
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    public Libro guardarLibroBuscado(String titulo) {
        var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + titulo.replace(" ", "+"));
        var datos = conversor.obtenerDatos(json, Datos.class);

        if (datos != null && datos.resultados() != null && !datos.resultados().isEmpty()) {
            DatosLibro datosLibro = datos.resultados().get(0);
            // Verificar si el libro ya existe
            Optional<Libro> libroExistente = libroRepository.findByTitulo(datosLibro.titulo());
            if (libroExistente.isPresent()) {
                System.out.println("El libro ya está registrado.");
                return libroExistente.get();
            }

            Autor autor = new Autor();
            if (datosLibro.autores() != null && !datosLibro.autores().isEmpty()) {
                var datosAutor = datosLibro.autores().get(0);
                autor.setNombre(datosAutor.nombre());
                autor.setAnioNacimiento(datosAutor.anioNacimiento());
                autor.setAnioFallecimiento(datosAutor.anioFallecimiento());
                // Verificar si el autor ya existe
                Optional<Autor> autorExistente = autorRepository.findByNombre(datosAutor.nombre());
                if (autorExistente.isPresent()) {
                    autor = autorExistente.get();
                } else {
                    autor = autorRepository.save(autor);
                }
            }

            Libro libro = new Libro();
            libro.setTitulo(datosLibro.titulo());
            libro.setIdioma(datosLibro.idiomas().get(0));
            libro.setNumeroDeDescargas(datosLibro.numeroDeDescargas());
            libro.setAutor(autor);
            return libroRepository.save(libro);
        } else {
            System.out.println("Libro no encontrado.");
            return null;
        }
    }

    public java.util.List<Libro> listarLibrosRegistrados() {
        return libroRepository.findAll();
    }

    public java.util.List<Autor> listarAutoresRegistrados() {
        return autorRepository.findAll();
    }

    public java.util.List<Autor> listarAutoresVivosEnAnio(Integer anio) {
        return autorRepository.findAutoresVivosEnAnio(anio);
    }

    public java.util.List<Libro> listarLibrosPorIdioma(String idioma) {
        return libroRepository.findByIdioma(idioma);
    }
}
