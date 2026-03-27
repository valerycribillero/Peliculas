package com.actividad.streaming.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.actividad.streaming.repository.StreamingRepository;

@Service
public class StreamingService {

    private final StreamingRepository repository;

    public StreamingService(StreamingRepository repository) {
        this.repository = repository;
    }

    // AGREGAR
    public String agregarPeliculas(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre de la película no puede ser vacío ni nulo";
        }

        if (repository.existePeliculas(nombre)) {
            return "La película ya existe";
        }

        repository.agregarPeliculas(nombre);
        return "Película agregada correctamente";
    }

    // LISTAR
    public List<String> listarPeliculas() {
        return repository.listarPeliculas();
    }

    // ELIMINAR
    public String eliminarPeliculas(String nombre) {
        if (!repository.existePeliculas(nombre)) {
            return "Película no encontrada";
        }

        repository.eliminarPeliculas(nombre);
        return "Película eliminada correctamente";
    }

    // MODIFICAR
    public String modificarPeliculas(String antiguo, String nuevo) {
        if (!repository.existePeliculas(antiguo)) {
            return "Película no encontrada";
        }

        if (nuevo == null || nuevo.trim().isEmpty()) {
            return "El nuevo nombre no puede ser vacío ni nulo";
        }

        if (repository.existePeliculas(nuevo)) {
            return "La película ya existe";
        }

        repository.modificarPeliculas(antiguo, nuevo);
        return "Película actualizada correctamente";
    }

    // BUSCAR
    public String buscarPeliculas(String nombre) {
        if (repository.existePeliculas(nombre)) {
            return "La película existe: " + nombre;
        }
        return "Película no encontrada";
    }
}
