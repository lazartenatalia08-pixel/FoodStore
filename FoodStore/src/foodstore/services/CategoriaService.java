/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodstore.services;

import foodstore.entities.Categoria;
import java.util.ArrayList;

public class CategoriaService {

    private ArrayList<Categoria> categorias;
    private Long nextId;

    public CategoriaService() {
        categorias = new ArrayList<>();
        nextId = 1L;
    }

    public void crearCategoria(Categoria categoria) {

        if (categoria.getNombre() == null
                || categoria.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El nombre de la categoría no puede estar vacío");
        }

        if (categoria.getDescripcion() == null
                || categoria.getDescripcion().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "La descripción no puede estar vacía");
        }

        if (existeCategoria(categoria.getNombre())) {

            throw new IllegalArgumentException(
                    "Ya existe una categoría con ese nombre");
        }

        categoria.setId(nextId);
        nextId++;

        categorias.add(categoria);
    }

    public ArrayList<Categoria> listarCategorias() {

        ArrayList<Categoria> activas = new ArrayList<>();

        for (Categoria categoria : categorias) {

            if (!categoria.isEliminado()) {
                activas.add(categoria);
            }
        }

        return activas;
    }

    public Categoria buscarPorId(Long id) {

        for (Categoria categoria : categorias) {

            if (categoria.getId().equals(id)
                    && !categoria.isEliminado()) {

                return categoria;
            }
        }

        return null;
    }

    public boolean editarCategoria(Long id,
                                   String nombre,
                                   String descripcion) {

        Categoria categoria = buscarPorId(id);

        if (categoria == null) {
            return false;
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío");
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripción no puede estar vacía");
        }

        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);

        return true;
    }

    public boolean eliminarCategoria(Long id) {

        Categoria categoria = buscarPorId(id);

        if (categoria == null) {
            return false;
        }

        categoria.setEliminado(true);

        return true;
    }

    public boolean existeCategoria(String nombre) {

        for (Categoria categoria : categorias) {

            if (!categoria.isEliminado()
                    && categoria.getNombre()
                            .equalsIgnoreCase(nombre)) {

                return true;
            }
        }

        return false;
    }
}