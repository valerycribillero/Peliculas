package com.actividad.streaming.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.actividad.streaming.service.StreamingService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/peliculas")
public class StreamingController {
    
    private final StreamingService service;

    public StreamingController(StreamingService service) {
        this.service = service;
    }
    @GetMapping
    public List <String> listarPeliculas() {
        return service.listarPeliculas();
    }
    @PostMapping
    public String agregar(@RequestBody java.util.Map <String, String> body) {
        String nombre = body.get("nombre");
        service.agregarPeliculas(nombre);
        return "Pelicula agregada";
    }
    @DeleteMapping("/eliminar/{nombre}")
    public String eliminarPeliculas(@PathVariable String nombre) {
        service.eliminarPeliculas(nombre);
        return "Pelicula eliminada";
    }
    @PutMapping("/modificar")
    public String modificarPeliculas(@RequestBody Map <String, String> body) {
        String antiguo = body.get("antiguo");
        String nuevo = body.get("nuevo");
        service.modificarPeliculas(antiguo, nuevo);
        return "Pelicula actualizada correctamente";
    }
    @GetMapping("/buscar/{nombre}")
    public String buscarPeliculas(@PathVariable String nombre) {
        return service.buscarPeliculas(nombre);
    }
    
}
