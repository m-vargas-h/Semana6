package com.duoc.Semana6.service;

import com.duoc.Semana6.model.Videojuego;
import java.util.List;
import java.util.Optional;

public interface VideojuegoService {

    // Listar todos los videojuegos
    List<Videojuego> listarVideojuegos();

    // Buscar videojuego por ID
    Optional<Videojuego> buscarVideojuego(int id);

    // Buscar videojuego por título
    Optional<Videojuego> buscarVideojuegoPorTitulo(String titulo);

    // Listar videojuegos filtrados por plataforma
    List<Videojuego> listarVideojuegosPorPlataforma(String plataforma);
}