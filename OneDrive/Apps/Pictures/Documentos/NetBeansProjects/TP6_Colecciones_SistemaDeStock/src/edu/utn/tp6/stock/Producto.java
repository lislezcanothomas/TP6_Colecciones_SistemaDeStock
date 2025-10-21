/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.utn.tp6.stock;

/**
 *
 * @author lislezcanothomas
 */
public class Producto {
    private String id;                    // Identificador único
    private String nombre;                // Nombre del producto
    private double precio;                // Precio actual
    private int cantidad;                 // Stock disponible
    private CategoriaProducto categoria;  // Categoría

    // Constructor completo
    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    // Constructor sobrecargado (sin cantidad -> por defecto 0)
    public Producto(String id, String nombre, double precio, CategoriaProducto categoria) {
        this(id, nombre, precio, 0, categoria);
    }

    // Getters y setters (encapsulamiento)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }

    // Muestra la información formateada del producto
    public void mostrarInfo() {
        System.out.println(toString());
    }

    // Representación amigable para depuración y listados
    @Override
    public String toString() {
        return "Producto{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=$" + String.format("%.2f", precio) +
                ", cantidad=" + cantidad +
                ", categoria=" + categoria + " (" + categoria.getDescripcion() + ")" +
                '}';
    }
}