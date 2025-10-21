/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.utn.tp6.stock;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author lislezcanothomas
 */

public class Inventario {

    private final List<Producto> productos = new ArrayList<>();

    // Agregar producto (si el id no existe)
    public boolean agregarProducto(Producto p) {
        if (p == null) return false;
        if (buscarProductoPorId(p.getId()) != null) return false; // evita duplicados por ID
        return productos.add(p);
    }

    // Listar todos los productos
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("(Inventario vacío)");
            return;
        }
        productos.forEach(Producto::mostrarInfo);
    }

    // Buscar por ID (retorna null si no existe)
    public Producto buscarProductoPorId(String id) {
        if (id == null) return null;
        for (Producto p : productos) {
            if (id.equalsIgnoreCase(p.getId())) {
                return p;
            }
        }
        return null;
    }

    // Eliminar por ID
    public boolean eliminarProducto(String id) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            return productos.remove(p);
        }
        return false;
    }

    // Actualizar stock (cantidad) por ID
    public boolean actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setCantidad(nuevaCantidad);
            return true;
        }
        return false;
    }

    // Filtrar por categoría
    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // Total de unidades en stock (suma de cantidades)
    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getCantidad();
        }
        return total;
    }

    // Producto con mayor stock (null si inventario vacío)
    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;
        return productos.stream()
                .max(Comparator.comparingInt(Producto::getCantidad))
                .orElse(null);
    }

    // Filtrar por rango de precio [min, max]
    public List<Producto> filtrarProductosPorPrecio(double min, double max) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // Mostrar categorías disponibles con descripción (desde el enum)
    public void mostrarCategoriasDisponibles() {
        for (CategoriaProducto c : CategoriaProducto.values()) {
            System.out.println(c.name() + " -> " + c.getDescripcion());
        }
    }
}