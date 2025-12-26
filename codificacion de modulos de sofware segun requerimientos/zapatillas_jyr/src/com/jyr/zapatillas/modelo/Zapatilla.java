package com.jyr.zapatillas.modelo;

/**
 * Clase de modelo para la entidad Zapatilla.
 * Cumple con los estándares de nombramiento de clases y variables.
 */
public class Zapatilla {

    // Nombramiento de variables: camelCase
    private int idZapatilla;
    private String nombre;
    private String marca;
    private double talla;
    private double precio;
    private int stock;
    private String descripcion;

    // Constructor vacío
    public Zapatilla() {
    }

    // Constructor completo
    public Zapatilla(int idZapatilla, String nombre, String marca, double talla, double precio, int stock, String descripcion) {
        this.idZapatilla = idZapatilla;
        this.nombre = nombre;
        this.marca = marca;
        this.talla = talla;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
    }

    // Constructor sin ID (para inserción)
    public Zapatilla(String nombre, String marca, double talla, double precio, int stock, String descripcion) {
        this.nombre = nombre;
        this.marca = marca;
        this.talla = talla;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
    }

    // Nombramiento de métodos: camelCase (getters y setters)
    public int getIdZapatilla() {
        return idZapatilla;
    }

    public void setIdZapatilla(int idZapatilla) {
        this.idZapatilla = idZapatilla;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTalla() {
        return talla;
    }

    public void setTalla(double talla) {
        this.talla = talla;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Método toString para fácil visualización
    @Override
    public String toString() {
        return "Zapatilla{" +
                "id=" + idZapatilla +
                ", nombre='" + nombre + '\'' +
                ", marca='" + marca + '\'' +
                ", talla=" + talla +
                ", precio=" + precio +
                ", stock=" + stock +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
