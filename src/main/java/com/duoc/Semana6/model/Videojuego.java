package com.duoc.Semana6.model;

public class Videojuego {
    
    /**
     * Clase modelo para representar un videojuego. 
     * Contiene atributos básicos como id, título, precio, plataforma y disponibilidad.
     */
    private int id;
    private String titulo;
    private int precio;
    private String plataforma;
    private boolean disponibilidad;

    /**
     * Constructor vacío necesario para frameworks como Spring o JPA, aunque en este caso no se esté
     *  utilizando una base de datos real. Permite crear instancias de Videojuego sin necesidad de 
     * proporcionar todos los datos de inmediato.
     */
    public Videojuego() {
    }

    /**
     * Constructor con parámetros para inicializar un videojuego con todos sus atributos.
     * @param id                Identificador único del videojuego.
     * @param titulo            Título del videojuego.
     * @param precio            Precio del videojuego.
     * @param plataforma        Plataforma en la que está disponible el videojuego (por ejemplo, PC, PS5, Xbox).
     * @param disponibilidad    Indica si el videojuego está disponible para su compra o no.
     */
    public Videojuego(int id, String titulo, int precio, String plataforma, boolean disponibilidad) {
        this.id = id;
        this.titulo = titulo;
        this.precio = precio;
        this.plataforma = plataforma;
        this.disponibilidad = disponibilidad;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
} 