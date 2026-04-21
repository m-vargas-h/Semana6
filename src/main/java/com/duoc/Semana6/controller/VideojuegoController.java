package com.duoc.Semana6.controller;

import com.duoc.Semana6.model.Videojuego;
import com.duoc.Semana6.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Controlador REST para gestionar los endpoints del catálogo de videojuegos
@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    /**
     * El servicio de videojuegos que proporciona la lógica de negocio para gestionar el catálogo de videojuegos.
     */
    @Autowired
    private VideojuegoService videojuegoService;

    /**
     * Endpoint para listar todos los videojuegos disponibles en el catálogo.
     * @return ResponseEntity con la lista de videojuegos y estado HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Videojuego>> listarVideojuegos() {
        List<Videojuego> videojuegos = videojuegoService.listarVideojuegos();
        return ResponseEntity.ok(videojuegos);
    }

    /**
     * Busca un videojuego por su ID.
     * @param id
     * @return ResponseEntity con el videojuego encontrado o 404 si no se encuentra
     */
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscarVideojuego(@PathVariable int id) {
        return videojuegoService.buscarVideojuego(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Busca un videojuego por su título.
     * @param titulo El título del videojuego a buscar
     * @return ResponseEntity con el videojuego encontrado o 404 si no se encuentra
     */
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<Videojuego> buscarVideojuegoPorTitulo(@PathVariable String titulo) {
        return videojuegoService.buscarVideojuegoPorTitulo(titulo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para listar videojuegos por plataforma.
     * @param plataforma La plataforma por la cual filtrar los videojuegos (e.g., "PC", "PlayStation", "Xbox")
     * @return ResponseEntity con la lista de videojuegos que coinciden con la plataforma y estado HTTP 200 OK
     */
    @GetMapping("/plataforma/{plataforma}")
    public ResponseEntity<List<Videojuego>> listarVideojuegosPorPlataforma(@PathVariable String plataforma) {
        List<Videojuego> videojuegos = videojuegoService.listarVideojuegosPorPlataforma(plataforma);
        return ResponseEntity.ok(videojuegos);
    }
}