/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodstore.services;

import foodstore.entities.Usuario;
import java.util.ArrayList;

public class UsuarioService {

    private ArrayList<Usuario> usuarios;
    private Long nextId;

    public UsuarioService() {

        usuarios = new ArrayList<>();
        nextId = 1L;
    }

    public void crearUsuario(Usuario usuario) {

        if (usuario.getMail() == null
                || usuario.getMail().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El mail no puede estar vacío.");
        }

        if (existeMail(usuario.getMail())) {

            throw new IllegalArgumentException(
                    "Ya existe un usuario con ese mail.");
        }

        usuario.setId(nextId);
        nextId++;

        usuarios.add(usuario);
    }

    public ArrayList<Usuario> listarUsuarios() {

        ArrayList<Usuario> activos = new ArrayList<>();

        for (Usuario usuario : usuarios) {

            if (!usuario.isEliminado()) {

                activos.add(usuario);
            }
        }

        return activos;
    }

    public Usuario buscarPorId(Long id) {

        for (Usuario usuario : usuarios) {

            if (usuario.getId().equals(id)
                    && !usuario.isEliminado()) {

                return usuario;
            }
        }

        return null;
    }

    public boolean existeMail(String mail) {

        for (Usuario usuario : usuarios) {

            if (!usuario.isEliminado()
                    && usuario.getMail()
                    .equalsIgnoreCase(mail)) {

                return true;
            }
        }

        return false;
    }

    public boolean editarUsuario(Long id,
                                 String nombre,
                                 String apellido,
                                 String mail,
                                 String celular,
                                 String password) {

        Usuario usuario = buscarPorId(id);

        if (usuario == null) {

            return false;
        }

        for (Usuario u : usuarios) {

            if (!u.getId().equals(id)
                    && !u.isEliminado()
                    && u.getMail().equalsIgnoreCase(mail)) {

                throw new IllegalArgumentException(
                        "Ya existe otro usuario con ese mail.");
            }
        }

        usuario.setNombre(nombre);
        usuario.setApellido(apellido);
        usuario.setMail(mail);
        usuario.setCelular(celular);
        usuario.setPassword(password);

        return true;
    }

    public boolean eliminarUsuario(Long id) {

        Usuario usuario = buscarPorId(id);

        if (usuario != null) {

            usuario.setEliminado(true);

            return true;
        }

        return false;
    }
}