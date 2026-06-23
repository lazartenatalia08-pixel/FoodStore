/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodstore.services;

import foodstore.entities.Pedido;
import foodstore.enums.Estado;
import foodstore.enums.FormaPago;
import foodstore.exceptions.EntidadNoEncontradaException;
import java.util.ArrayList;

public class PedidoService {

    private ArrayList<Pedido> pedidos;
    private Long nextId;

    public PedidoService() {

        pedidos = new ArrayList<>();
        nextId = 1L;
    }

    public void crearPedido(Pedido pedido) {

        if (pedido.getUsuario() == null) {

            throw new IllegalArgumentException(
                    "El pedido debe tener un usuario asociado."
            );
        }

        if (pedido.getDetalles().isEmpty()) {

            throw new IllegalArgumentException(
                    "El pedido debe tener al menos un detalle."
            );
        }

        pedido.setId(nextId);
        nextId++;

        pedido.calcularTotal();

        pedidos.add(pedido);
    }

    public ArrayList<Pedido> listarPedidos() {

        ArrayList<Pedido> activos = new ArrayList<>();

        for (Pedido pedido : pedidos) {

            if (!pedido.isEliminado()) {

                activos.add(pedido);
            }
        }

        return activos;
    }

    public Pedido buscarPorId(Long id)
        throws EntidadNoEncontradaException {

    System.out.println("Buscando pedido ID: " + id);

    for (Pedido pedido : pedidos) {

        System.out.println(
                "Pedido encontrado en lista -> ID: "
                + pedido.getId());

        if (pedido.getId().equals(id)
                && !pedido.isEliminado()) {

            return pedido;
        }
    }

    throw new EntidadNoEncontradaException(
            "Pedido con ID " + id + " no encontrado."
    );
}

    public boolean actualizarEstado(Long id,
                                    Estado estado) {

        try {

            Pedido pedido = buscarPorId(id);

            pedido.setEstado(estado);

            return true;

        } catch (EntidadNoEncontradaException e) {

            return false;
        }
    }

    public boolean actualizarFormaPago(Long id,
                                       FormaPago formaPago) {

        try {

            Pedido pedido = buscarPorId(id);

            pedido.setFormaPago(formaPago);

            return true;

        } catch (EntidadNoEncontradaException e) {

            return false;
        }
    }

    public boolean eliminarPedido(Long id) {

        try {

            Pedido pedido = buscarPorId(id);

            pedido.setEliminado(true);

            return true;

        } catch (EntidadNoEncontradaException e) {

            return false;
        }
    }
}