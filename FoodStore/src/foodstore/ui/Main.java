/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodstore.ui;

import foodstore.entities.Categoria;
import foodstore.entities.Producto;
import foodstore.entities.Usuario;
import foodstore.entities.Pedido;

import foodstore.enums.Rol;
import foodstore.enums.Estado;
import foodstore.enums.FormaPago;

import foodstore.services.CategoriaService;
import foodstore.services.ProductoService;
import foodstore.services.UsuarioService;
import foodstore.services.PedidoService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CategoriaService categoriaService = new CategoriaService();
ProductoService productoService = new ProductoService();
UsuarioService usuarioService = new UsuarioService();
PedidoService pedidoService = new PedidoService();
        int opcion;

        do {

            System.out.println("\n===== FOOD STORE =====");
            System.out.println("1. Crear Categoria");
            System.out.println("2. Listar Categorias");
            System.out.println("3. Buscar Categoria por ID");
            System.out.println("4. Editar Categoria");
            System.out.println("5. Eliminar Categoria");
            System.out.println("6. Crear Producto");
            System.out.println("7. Listar Productos");
            System.out.println("8. Crear Usuario");
System.out.println("9. Listar Usuarios");

System.out.println("10. Crear Pedido");
System.out.println("11. Listar Pedidos");
System.out.println("12. Actualizar Estado Pedido");
System.out.println("13. Eliminar Producto");
System.out.println("14. Eliminar Usuario");
System.out.println("15. Eliminar Pedido");
System.out.println("16. Editar Producto");
System.out.println("17. Editar Usuario");
System.out.println("0. Salir");

            System.out.print("Opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    scanner.nextLine();

                    System.out.println("\n--- NUEVA CATEGORIA ---");

                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Descripcion: ");
                    String descripcion = scanner.nextLine();

                    Categoria categoria = new Categoria();

                    categoria.setNombre(nombre);
                    categoria.setDescripcion(descripcion);

                    categoriaService.crearCategoria(categoria);

                    System.out.println("Categoria creada correctamente.");

                    break;

                case 2:

                    System.out.println("\n--- LISTA DE CATEGORIAS ---");

                    if (categoriaService.listarCategorias().isEmpty()) {

                        System.out.println("No hay categorias cargadas.");

                    } else {

                        for (Categoria c : categoriaService.listarCategorias()) {

                            System.out.println(c);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Ingrese ID: ");
                    Long idBuscar = scanner.nextLong();

                    Categoria encontrada = categoriaService.buscarPorId(idBuscar);

                    if (encontrada != null) {

                        System.out.println(encontrada);

                    } else {

                        System.out.println("Categoria no encontrada.");
                    }

                    break;

                case 4:

                    System.out.print("Ingrese ID de la categoria: ");
                    Long idEditar = scanner.nextLong();

                    scanner.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();

                    System.out.print("Nueva descripcion: ");
                    String nuevaDescripcion = scanner.nextLine();

                    if (categoriaService.editarCategoria(
                            idEditar,
                            nuevoNombre,
                            nuevaDescripcion)) {

                        System.out.println("Categoria actualizada correctamente.");

                    } else {

                        System.out.println("Categoria no encontrada.");
                    }

                    break;

                case 5:

                    System.out.print("Ingrese ID a eliminar: ");
                    Long idEliminar = scanner.nextLong();

                    if (categoriaService.eliminarCategoria(idEliminar)) {

                        System.out.println("Categoria eliminada correctamente.");

                    } else {

                        System.out.println("Categoria no encontrada.");
                    }

                    break;

                case 6:

                    if (categoriaService.listarCategorias().isEmpty()) {

                        System.out.println("Primero debe crear una categoria.");
                        break;
                    }

                    scanner.nextLine();

                    System.out.println("\n--- NUEVO PRODUCTO ---");

                    System.out.print("Nombre: ");
                    String nombreProducto = scanner.nextLine();

                    System.out.print("Precio: ");
                    Double precio = scanner.nextDouble();

                    scanner.nextLine();

                    System.out.print("Descripcion: ");
                    String descripcionProducto = scanner.nextLine();

                    System.out.print("Stock: ");
                    Integer stock = scanner.nextInt();

                    System.out.println("\nCategorias disponibles:");

                    for (Categoria c : categoriaService.listarCategorias()) {

                        System.out.println(c);
                    }

                    System.out.print("ID Categoria: ");
                    Long idCategoria = scanner.nextLong();

                    Categoria categoriaProducto =
                            categoriaService.buscarPorId(idCategoria);

                    if (categoriaProducto == null) {

                        System.out.println("Categoria no encontrada.");
                        break;
                    }

                    Producto producto = new Producto();

                    producto.setNombre(nombreProducto);
                    producto.setPrecio(precio);
                    producto.setDescripcion(descripcionProducto);
                    producto.setStock(stock);
                    producto.setDisponible(true);
                    producto.setCategoria(categoriaProducto);

                    try {

                        productoService.crearProducto(producto);

                        System.out.println("Producto creado correctamente.");

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 7:

                    System.out.println("\n--- LISTA DE PRODUCTOS ---");

                    if (productoService.listarProductos().isEmpty()) {

                        System.out.println("No hay productos cargados.");

                    } else {

                        for (Producto p : productoService.listarProductos()) {

                            System.out.println(p);
                        }
                    }

                    break;

                case 8:

                    scanner.nextLine();

                    System.out.println("\n--- NUEVO USUARIO ---");

                    Usuario usuario = new Usuario();

                    System.out.print("Nombre: ");
                    usuario.setNombre(scanner.nextLine());

                    System.out.print("Apellido: ");
                    usuario.setApellido(scanner.nextLine());

                    System.out.print("Mail: ");
                    usuario.setMail(scanner.nextLine());

                    System.out.print("Celular: ");
                    usuario.setCelular(scanner.nextLine());

                    System.out.print("Password: ");
                    usuario.setPassword(scanner.nextLine());

                    usuario.setRol(Rol.USUARIO);

                    usuarioService.crearUsuario(usuario);

                    System.out.println("Usuario creado correctamente.");

                    break;

                case 9:

                    System.out.println("\n--- LISTA DE USUARIOS ---");

                    if (usuarioService.listarUsuarios().isEmpty()) {

                        System.out.println("No hay usuarios cargados.");

                    } else {

                        for (Usuario u : usuarioService.listarUsuarios()) {

                            System.out.println(u);
                        }
                    }

                    break;
                    case 10:

    if (usuarioService.listarUsuarios().isEmpty()) {

        System.out.println("Debe existir al menos un usuario.");
        break;
    }

    if (productoService.listarProductos().isEmpty()) {

        System.out.println("Debe existir al menos un producto.");
        break;
    }

    System.out.println("\n--- NUEVO PEDIDO ---");

    System.out.println("\nUsuarios disponibles:");

    for (Usuario u : usuarioService.listarUsuarios()) {

        System.out.println(u);
    }

    System.out.print("Ingrese ID del usuario: ");
    Long idUsuario = scanner.nextLong();

    Usuario usuarioPedido;

try {

    usuarioPedido =
            usuarioService.buscarPorId(idUsuario);

} catch (Exception e) {

    System.out.println(e.getMessage());
    break;
}
    if (usuarioPedido == null) {

        System.out.println("Usuario no encontrado.");
        break;
    }

    Pedido pedido = new Pedido();

    pedido.setFecha(LocalDate.now());
    pedido.setEstado(Estado.PENDIENTE);
    pedido.setFormaPago(FormaPago.EFECTIVO);
    pedido.setUsuario(usuarioPedido);

    scanner.nextLine();

    String continuar;

    do {

        System.out.println("\nProductos disponibles:");

        for (Producto p : productoService.listarProductos()) {

            System.out.println(p);
        }

        System.out.print("Ingrese ID del producto: ");
        Long idProducto = scanner.nextLong();

        Producto productoPedido;

        try {

            productoPedido =
                    productoService.buscarPorId(idProducto);

        } catch (Exception e) {

            System.out.println(e.getMessage());
            break;
        }

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();

        double subtotal =
                cantidad * productoPedido.getPrecio();

        pedido.addDetallePedido(
                cantidad,
                subtotal,
                productoPedido);

        scanner.nextLine();

        System.out.print("Agregar otro producto? (S/N): ");

        continuar = scanner.nextLine();

    } while (continuar.equalsIgnoreCase("S"));

    pedidoService.crearPedido(pedido);

    System.out.println("Pedido creado correctamente.");

    break;
    case 11:

    System.out.println("\n--- LISTA DE PEDIDOS ---");

    if (pedidoService.listarPedidos().isEmpty()) {

        System.out.println("No hay pedidos cargados.");

    } else {

        for (Pedido p : pedidoService.listarPedidos()) {

            System.out.println(p);
        }
    }

    break;
    case 12:

    System.out.println("\n--- ACTUALIZAR ESTADO PEDIDO ---");

    for (Pedido p : pedidoService.listarPedidos()) {

        System.out.println(p);
    }

    System.out.print("Ingrese ID del pedido: ");
    Long idPedidoEstado = scanner.nextLong();

    System.out.println("1. PENDIENTE");
    System.out.println("2. CONFIRMADO");
    System.out.println("3. TERMINADO");
    System.out.println("4. CANCELADO");

    System.out.print("Seleccione estado: ");
    int opcionEstado = scanner.nextInt();

    Estado nuevoEstado = null;

    switch (opcionEstado) {

        case 1:
            nuevoEstado = Estado.PENDIENTE;
            break;

        case 2:
            nuevoEstado = Estado.CONFIRMADO;
            break;

        case 3:
            nuevoEstado = Estado.TERMINADO;
            break;

        case 4:
            nuevoEstado = Estado.CANCELADO;
            break;
    }
    
System.out.println("\nFORMA DE PAGO");

System.out.println("1. TARJETA");
System.out.println("2. TRANSFERENCIA");
System.out.println("3. EFECTIVO");

System.out.print("Seleccione forma de pago: ");
int opcionPago = scanner.nextInt();

FormaPago nuevaFormaPago = null;

switch (opcionPago) {

    case 1:
        nuevaFormaPago = FormaPago.TARJETA;
        break;

    case 2:
        nuevaFormaPago = FormaPago.TRANSFERENCIA;
        break;

    case 3:
        nuevaFormaPago = FormaPago.EFECTIVO;
        break;

    default:
        System.out.println("Forma de pago invalida.");
}

 

    if (pedidoService.actualizarEstado(
        idPedidoEstado,
        nuevoEstado)) {

    pedidoService.actualizarFormaPago(
            idPedidoEstado,
            nuevaFormaPago);

    System.out.println(
            "Estado y forma de pago actualizados correctamente.");

} else {

    System.out.println(
            "Pedido no encontrado.");
}
    break;
        
case 13:

    System.out.println("\n--- ELIMINAR PRODUCTO ---");

    for (Producto p : productoService.listarProductos()) {

        System.out.println(p);
    }

    System.out.print("Ingrese ID del producto: ");
    Long idProductoEliminar = scanner.nextLong();

    if (productoService.eliminarProducto(idProductoEliminar)) {

        System.out.println("Producto eliminado correctamente.");

    } else {

        System.out.println("Producto no encontrado.");
    }

    break;

case 14:

    System.out.println("\n--- ELIMINAR USUARIO ---");

    for (Usuario u : usuarioService.listarUsuarios()) {

        System.out.println(u);
    }

    System.out.print("Ingrese ID del usuario: ");
    Long idUsuarioEliminar = scanner.nextLong();

    if (usuarioService.eliminarUsuario(idUsuarioEliminar)) {

        System.out.println("Usuario eliminado correctamente.");

    } else {

        System.out.println("Usuario no encontrado.");
    }

    break;

case 15:

    System.out.println("\n--- ELIMINAR PEDIDO ---");

    for (Pedido p : pedidoService.listarPedidos()) {

        System.out.println(p);
    }

    System.out.print("Ingrese ID del pedido: ");
    Long idPedidoEliminar = scanner.nextLong();

    if (pedidoService.eliminarPedido(idPedidoEliminar)) {

        System.out.println("Pedido eliminado correctamente.");

    } else {

        System.out.println("Pedido no encontrado.");
    }

    break;
    case 16:

    System.out.println("\n--- EDITAR PRODUCTO ---");

    for (Producto p : productoService.listarProductos()) {

        System.out.println(p);
    }

    System.out.print("Ingrese ID del producto: ");
    Long idProductoEditar = scanner.nextLong();

    scanner.nextLine();

    System.out.print("Nuevo nombre: ");
    String nuevoNombreProducto = scanner.nextLine();

    System.out.print("Nuevo precio: ");
    Double nuevoPrecio = scanner.nextDouble();

    scanner.nextLine();

    System.out.print("Nueva descripcion: ");
    String nuevaDescripcionProducto = scanner.nextLine();

    System.out.print("Nuevo stock: ");
    Integer nuevoStock = scanner.nextInt();

    try {

        if (productoService.editarProducto(
                idProductoEditar,
                nuevoNombreProducto,
                nuevoPrecio,
                nuevaDescripcionProducto,
                nuevoStock)) {

            System.out.println("Producto actualizado correctamente.");

        } else {

            System.out.println("Producto no encontrado.");
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }

    break;
    case 17:

    System.out.println("\n--- EDITAR USUARIO ---");

    for (Usuario u : usuarioService.listarUsuarios()) {

        System.out.println(u);
    }

    System.out.print("Ingrese ID del usuario: ");
    Long idUsuarioEditar = scanner.nextLong();

    scanner.nextLine();

    System.out.print("Nombre: ");
    String nombreUsuario = scanner.nextLine();

    System.out.print("Apellido: ");
    String apellidoUsuario = scanner.nextLine();

    System.out.print("Mail: ");
    String mailUsuario = scanner.nextLine();

    System.out.print("Celular: ");
    String celularUsuario = scanner.nextLine();

    System.out.print("Password: ");
    String passwordUsuario = scanner.nextLine();

    try {

        if (usuarioService.editarUsuario(
                idUsuarioEditar,
                nombreUsuario,
                apellidoUsuario,
                mailUsuario,
                celularUsuario,
                passwordUsuario)) {

            System.out.println(
                    "Usuario actualizado correctamente.");

        } else {

            System.out.println(
                    "Usuario no encontrado.");
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }

    break;
                case 0:

                    System.out.println("Saliendo...");
                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}