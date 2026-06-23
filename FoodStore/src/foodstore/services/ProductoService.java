/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodstore.services;

import foodstore.entities.Producto;
import foodstore.exceptions.StockInvalidoException;
import foodstore.exceptions.EntidadNoEncontradaException;
import java.util.ArrayList;

public class ProductoService {

    private ArrayList<Producto> productos;
    private Long nextId;

    public ProductoService() {
        productos = new ArrayList<>();
        nextId = 1L;
    }

    public void crearProducto(Producto producto)
            throws StockInvalidoException {

        if (producto.getNombre() == null
                || producto.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }

        if (producto.getPrecio() == null
                || producto.getPrecio() < 0) {

            throw new IllegalArgumentException(
                    "El precio no puede ser negativo.");
        }

        if (producto.getStock() < 0) {

            throw new StockInvalidoException(
                    "El stock no puede ser negativo.");
        }

        producto.setId(nextId);
        nextId++;

        productos.add(producto);
    }

    public ArrayList<Producto> listarProductos() {

        ArrayList<Producto> activos = new ArrayList<>();

        for (Producto producto : productos) {

            if (!producto.isEliminado()) {
                activos.add(producto);
            }
        }

        return activos;
    }

    public Producto buscarPorId(Long id)
            throws EntidadNoEncontradaException {

        for (Producto producto : productos) {

            if (producto.getId().equals(id)
                    && !producto.isEliminado()) {

                return producto;
            }
        }

        throw new EntidadNoEncontradaException(
                "Producto con ID " + id + " no encontrado."
        );
    }

    public boolean editarProducto(Long id,
                                  String nombre,
                                  Double precio,
                                  String descripcion,
                                  Integer stock)
            throws StockInvalidoException {

        if (nombre == null || nombre.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }

        if (precio == null || precio < 0) {

            throw new IllegalArgumentException(
                    "El precio no puede ser negativo.");
        }

        if (stock < 0) {

            throw new StockInvalidoException(
                    "El stock no puede ser negativo.");
        }

        try {

            Producto producto = buscarPorId(id);

            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setDescripcion(descripcion);
            producto.setStock(stock);

            return true;

        } catch (EntidadNoEncontradaException e) {

            return false;
        }
    }

    public boolean eliminarProducto(Long id) {

        try {

            Producto producto = buscarPorId(id);

            producto.setEliminado(true);

            return true;

        } catch (EntidadNoEncontradaException e) {

            return false;
        }
    }
}