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

    // Inyección de dependencia del servicio
    @Autowired
    private VideojuegoService videojuegoService;

    // GET /api/videojuegos -> lista todos los videojuegos
    @GetMapping
    public ResponseEntity<List<Videojuego>> listarVideojuegos() {
        List<Videojuego> videojuegos = videojuegoService.listarVideojuegos();
        return ResponseEntity.ok(videojuegos);
    }

    // GET /api/videojuegos/{id} -> busca un videojuego por ID
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscarVideojuego(@PathVariable int id) {
        return videojuegoService.buscarVideojuego(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/videojuegos/titulo/{titulo} -> busca un videojuego por título
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<Videojuego> buscarVideojuegoPorTitulo(@PathVariable String titulo) {
        return videojuegoService.buscarVideojuegoPorTitulo(titulo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/videojuegos/plataforma/{plataforma} -> filtra videojuegos por plataforma
    @GetMapping("/plataforma/{plataforma}")
    public ResponseEntity<List<Videojuego>> listarVideojuegosPorPlataforma(@PathVariable String plataforma) {
        List<Videojuego> videojuegos = videojuegoService.listarVideojuegosPorPlataforma(plataforma);
        return ResponseEntity.ok(videojuegos);
    }
}