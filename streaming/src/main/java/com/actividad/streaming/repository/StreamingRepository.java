package com.actividad.streaming.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class StreamingRepository {

    private List<String> peliculas = new ArrayList<>();
    
    public StreamingRepository() {
        peliculas.add("Destino final");
        peliculas.add("El diablo viste a la moda");
        peliculas.add("Mario Galaxy");
        peliculas.add("Harry Potter y las reliquias de la muerte");
        peliculas.add("Tiburón");
    }
    public List<String> listarPeliculas() {
        return peliculas;
    }

    public void agregarPeliculas (String nombre) {
        peliculas.add(nombre);
    }

    public void eliminarPeliculas (String nombre) {
        peliculas.remove(nombre);
    }
     
    public void modificarPeliculas(String antiguo, String nuevo) {
        int index = peliculas.indexOf(antiguo);
        if (index != -1) {
            peliculas.set(index, nuevo);
        }
    }

    public String buscarPeliculas (String nombre) {
        if (peliculas.contains(nombre)) {
            return nombre;
        }
        return "Pelicula no encontrada";
    }
    public boolean existePeliculas(String nombre) {
        return peliculas.contains(nombre);
    }
}
