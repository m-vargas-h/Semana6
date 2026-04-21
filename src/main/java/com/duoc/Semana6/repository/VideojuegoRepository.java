package com.duoc.Semana6.repository;

import com.duoc.Semana6.model.Videojuego;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VideojuegoRepository {

    /**
     * Lista interna de videojuegos que simula una base de datos en memoria.
     */
    private List<Videojuego> videojuegos = new ArrayList<>();

    /**
     * Constructor que inicializa la lista de videojuegos con algunos datos de ejemplo.
     */
    public VideojuegoRepository() {
        // Poblado interno de datos con títulos de 2026 y precios en CLP
        videojuegos.add(new Videojuego(1, "Clair Obscur: Expedition 33", 65000, "PS5", true));
        videojuegos.add(new Videojuego(2, "Grand Theft Auto 6", 75000, "PS5", false)); //ejemplo de videojuego no disponible
        videojuegos.add(new Videojuego(3, "Resident Evil Requiem", 70000, "Xbox", true));
        videojuegos.add(new Videojuego(4, "Elden Ring", 45000, "PC", true));
        videojuegos.add(new Videojuego(5, "Silent Hill f", 65000, "PS5", true));
    }

    /**
     * Devuelve la lista completa de videojuegos.
     * @return {@code List<Videojuego>} con todos los videojuegos disponibles.
     */
    public List<Videojuego> obtenerTodos() {
        return videojuegos;
    }

    /**
     * Busca un videojuego por su ID.
     * @param id
     * @return {@code Optional<Videojuego>} que contiene el videojuego si se encuentra, o vacío si no se encuentra.
     */
    public Optional<Videojuego> buscarPorId(int id) {
        return videojuegos.stream()
                .filter(v -> v.getId() == id)
                .findFirst();
    }

    /**
     * Busca un videojuego por su título.
     * @param titulo
     * @return {@code Optional<Videojuego>} que contiene el videojuego si se encuentra, o vacío si no se encuentra.
     */
    public Optional<Videojuego> buscarPorTitulo(String titulo) {
        return videojuegos.stream()
                .filter(v -> v.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    /**
     * Busca videojuegos por plataforma.
     * @param plataforma
     * @return {@code List<Videojuego>} que contiene los videojuegos que coinciden con la plataforma dada.
     */
    public List<Videojuego> buscarPorPlataforma(String plataforma) {
        return videojuegos.stream()
                .filter(v -> v.getPlataforma().equalsIgnoreCase(plataforma))
                .collect(Collectors.toList());
    }
} 