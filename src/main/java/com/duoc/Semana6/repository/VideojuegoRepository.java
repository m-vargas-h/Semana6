package com.duoc.Semana6.repository;

import com.duoc.Semana6.model.Videojuego;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VideojuegoRepository {

    // Almacenamiento temporal en ArrayList
    private List<Videojuego> videojuegos = new ArrayList<>();

    public VideojuegoRepository() {
        // Poblado interno de datos con títulos de 2026 y precios en CLP
        videojuegos.add(new Videojuego(1, "Clair Obscur: Expedition 33", 65000, "PS5", true));
        videojuegos.add(new Videojuego(2, "Grand Theft Auto 6", 75000, "PS5", false)); //ejemplo de videojuego no disponible
        videojuegos.add(new Videojuego(3, "Resident Evil Requiem", 70000, "Xbox", true));
        videojuegos.add(new Videojuego(4, "Elden Ring", 45000, "PC", true));
        videojuegos.add(new Videojuego(5, "Silent Hill f", 65000, "PS5", true));
    }

    // Método para listar todos los videojuegos
    public List<Videojuego> obtenerTodos() {
        return videojuegos;
    }

    // Método para buscar por ID 
    // devuelve Optional para evitar NullPointerException
    public Optional<Videojuego> buscarPorId(int id) {
        return videojuegos.stream()
                .filter(v -> v.getId() == id)
                .findFirst();
    }

    // Método para buscar por Título 
    // devuelve Optional para evitar NullPointerException 
    public Optional<Videojuego> buscarPorTitulo(String titulo) {
        return videojuegos.stream()
                .filter(v -> v.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    // Método para filtrar por Plataforma
    public List<Videojuego> buscarPorPlataforma(String plataforma) {
        return videojuegos.stream()
                .filter(v -> v.getPlataforma().equalsIgnoreCase(plataforma))
                .collect(Collectors.toList());
    }
} 