package com.duoc.Semana6.service;

import com.duoc.Semana6.model.Videojuego;
import java.util.List;
import java.util.Optional;

public interface VideojuegoService {

    /**
     * Listar todos los videojuegos disponibles.
     * @return Lista de videojuegos.
     */
    List<Videojuego> listarVideojuegos();

    /**
     * Buscar un videojuego por su ID.
     * @param id ID del videojuego a buscar.
     * @return Optional que contiene el videojuego si se encuentra, o vacío si no se encuentra.
     */
    Optional<Videojuego> buscarVideojuego(int id);

    /**
     * Buscar un videojuego por su título.
     * @param titulo Título del videojuego a buscar.
     * @return Optional que contiene el videojuego si se encuentra, o vacío si no se encuentra.
     */
    Optional<Videojuego> buscarVideojuegoPorTitulo(String titulo);

    /**
     * Listar videojuegos filtrados por plataforma.
     * @param plataforma Plataforma por la que filtrar los videojuegos.
     * @return {@code List<Videojuego>} que contiene los videojuegos que coinciden con la plataforma dada.
     */
    List<Videojuego> listarVideojuegosPorPlataforma(String plataforma);
}