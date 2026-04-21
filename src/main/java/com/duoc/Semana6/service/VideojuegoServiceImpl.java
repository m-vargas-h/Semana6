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

    // Inyección de dependencia del repositorio
    @Autowired
    private VideojuegoRepository videojuegoRepository;

    // Devuelve la lista completa de videojuegos desde el repositorio
    @Override
    public List<Videojuego> listarVideojuegos() {
        return videojuegoRepository.obtenerTodos();
    }

    // Busca un videojuego por su ID a través del repositorio
    @Override
    public Optional<Videojuego> buscarVideojuego(int id) {
        return videojuegoRepository.buscarPorId(id);
    }

    // Busca un videojuego por su título
    @Override
    public Optional<Videojuego> buscarVideojuegoPorTitulo(String titulo) {
        return videojuegoRepository.buscarPorTitulo(titulo);
    }

    // Filtra y retorna los videojuegos disponibles para una plataforma específica
    @Override
    public List<Videojuego> listarVideojuegosPorPlataforma(String plataforma) {
        return videojuegoRepository.buscarPorPlataforma(plataforma);
    }
}