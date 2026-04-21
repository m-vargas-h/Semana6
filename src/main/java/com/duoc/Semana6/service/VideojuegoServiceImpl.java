package com.duoc.Semana6.service;

import com.duoc.Semana6.model.Videojuego;
import com.duoc.Semana6.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Implementación de la interfaz VideojuegoService
@Service
public class VideojuegoServiceImpl implements VideojuegoService {

    /**
     * Inyección del repositorio de videojuegos para acceder a los datos.
     */
    @Autowired
    private VideojuegoRepository videojuegoRepository;

    /**
     * Lista todos los videojuegos disponibles utilizando el repositorio.
     * @return Lista de videojuegos.
     */
    @Override
    public List<Videojuego> listarVideojuegos() {
        return videojuegoRepository.obtenerTodos();
    }

    /**
     * Busca un videojuego por su ID a través del repositorio.
     * @param id ID del videojuego a buscar.
     * @return Optional que contiene el videojuego si se encuentra, o vacío si no se encuentra.
     */
    @Override
    public Optional<Videojuego> buscarVideojuego(int id) {
        return videojuegoRepository.buscarPorId(id);
    }

    /**
     * Busca un videojuego por su título.
     * @param titulo Título del videojuego a buscar.
     * @return Optional que contiene el videojuego si se encuentra, o vacío si no se encuentra.
     */
    @Override
    public Optional<Videojuego> buscarVideojuegoPorTitulo(String titulo) {
        return videojuegoRepository.buscarPorTitulo(titulo);
    }

    /**
     * Listar videojuegos filtrados por plataforma.
     * @param plataforma Plataforma por la que filtrar los videojuegos.
     * @return Lista de videojuegos que coinciden con la plataforma dada.
     */
    @Override
    public List<Videojuego> listarVideojuegosPorPlataforma(String plataforma) {
        return videojuegoRepository.buscarPorPlataforma(plataforma);
    }
}