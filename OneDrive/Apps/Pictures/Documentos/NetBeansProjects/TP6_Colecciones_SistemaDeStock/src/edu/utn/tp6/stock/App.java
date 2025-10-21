/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.utn.tp6.stock;

/**
 *
 * @author lislezcanothomas
 */
import java.util.List;

public class App {
    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        // 1) Crear al menos cinco productos y agregarlos
        System.out.println("==== 1) Alta de productos ====");
        inventario.agregarProducto(new Producto("P001", "Yerba Mate Serena 1kg", 2200.0, 35, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("P002", "Auriculares BT A10", 9990.0, 12, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("P003", "Remera Oversize Negra", 5500.0, 25, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("P004", "Set Sábanas Queen", 18999.0, 6, CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("P005", "Snack Keto Mix 200g", 2890.0, 18, CategoriaProducto.ALIMENTOS));

        // 2) Listar todos los productos
        System.out.println("\n==== 2) Listado completo ====");
        inventario.listarProductos();

        // 3) Buscar un producto por ID
        System.out.println("\n==== 3) Buscar por ID (P003) ====");
        Producto buscado = inventario.buscarProductoPorId("P003");
        if (buscado != null) buscado.mostrarInfo();
        else System.out.println("No se encontró el producto.");

        // 4) Filtrar por categoría (ALIMENTOS)
        System.out.println("\n==== 4) Filtrar por categoría: ALIMENTOS ====");
        List<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        alimentos.forEach(Producto::mostrarInfo);

        // 5) Eliminar un producto por ID y listar restantes
        System.out.println("\n==== 5) Eliminar por ID (P002) y listar ====");
        boolean eliminado = inventario.eliminarProducto("P002");
        System.out.println("Eliminado: " + eliminado);
        inventario.listarProductos();

        // 6) Actualizar stock de un producto existente
        System.out.println("\n==== 6) Actualizar stock (P001 -> 40) ====");
        boolean actualizado = inventario.actualizarStock("P001", 40);
        System.out.println("Stock actualizado: " + actualizado);
        inventario.listarProductos();

        // 7) Mostrar el total de stock disponible
        System.out.println("\n==== 7) Total de unidades en stock ====");
        System.out.println("Total stock: " + inventario.obtenerTotalStock());

        // 8) Obtener el producto con mayor stock
        System.out.println("\n==== 8) Producto con mayor stock ====");
        Producto mayor = inventario.obtenerProductoConMayorStock();
        System.out.println(mayor != null ? mayor : "(Inventario vacío)");

        // 9) Filtrar productos con precios entre $1000 y $3000
        System.out.println("\n==== 9) Filtrar por precio [$1000, $3000] ====");
        List<Producto> rango = inventario.filtrarProductosPorPrecio(1000.0, 3000.0);
        if (rango.isEmpty()) System.out.println("(Sin resultados en ese rango)");
        else rango.forEach(Producto::mostrarInfo);

        // 10) Mostrar categorías disponibles con descripción
        System.out.println("\n==== 10) Categorías disponibles ====");
        inventario.mostrarCategoriasDisponibles();

        System.out.println("\n==== FIN ====");
    }
}
