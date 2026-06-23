/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Natalia
 */
import foodstore.entities.Producto;
import java.util.ArrayList;

public class ProductoService {

    private ArrayList<Producto> productos;
    private Long nextId;

    public ProductoService() {
        productos = new ArrayList<>();
        nextId = 1L;
    }

    public void crearProducto(Producto producto) {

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

    public Producto buscarPorId(Long id) {

        for (Producto producto : productos) {

            if (producto.getId().equals(id)
                    && !producto.isEliminado()) {

                return producto;
            }
        }

        return null;
    }

    public boolean editarProducto(Long id,
                                  String nombre,
                                  String descripcion,
                                  Double precio,
                                  Integer stock,
                                  String imagen,
                                  boolean disponible) {

        Producto producto = buscarPorId(id);

        if (producto != null) {

            producto.setNombre(nombre);
            producto.setDescripcion(descripcion);
            producto.setPrecio(precio);
            producto.setStock(stock);
            producto.setImagen(imagen);
            producto.setDisponible(disponible);

            return true;
        }

        return false;
    }

    public boolean eliminarProducto(Long id) {

        Producto producto = buscarPorId(id);

        if (producto != null) {

            producto.setEliminado(true);

            return true;
        }

        return false;
    }
}
