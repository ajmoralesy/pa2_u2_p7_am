[1mdiff --git a/src/main/java/uce/edu/ec/pa/grupo/u2/Main.java b/src/main/java/uce/edu/ec/pa/grupo/u2/Main.java[m
[1mindex 9957f8c..29596e8 100644[m
[1m--- a/src/main/java/uce/edu/ec/pa/grupo/u2/Main.java[m
[1m+++ b/src/main/java/uce/edu/ec/pa/grupo/u2/Main.java[m
[36m@@ -1,21 +1,23 @@[m
[31m-package uce.edu.ec.pa.grupo.u2;[m
[32m+[m[32mpackage uce.edu.ec.pa.grupo.u2.pedidos;[m
 [m
[31m-import java.time.LocalDate;[m
[31m-import java.time.LocalDateTime;[m
[32m+[m[32mimport java.util.List;[m
[32m+[m[32mimport java.util.Optional;[m
 [m
 import io.quarkus.runtime.Quarkus;[m
 import io.quarkus.runtime.QuarkusApplication;[m
 import io.quarkus.runtime.annotations.QuarkusMain;[m
 import jakarta.inject.Inject;[m
[32m+[m
[32m+[m[32mimport uce.edu.ec.pa.grupo.u2.pedidos.application.PedidoService;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.application.ClienteService;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.application.DetallePedidoService;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.application.FacturaService;[m
[31m-import uce.edu.ec.pa.grupo.u2.pedidos.application.PedidoService;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.application.VentaService;[m
[32m+[m
[32m+[m[32mimport uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;[m
[31m-import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;[m
 import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Venta;[m
 [m
 @QuarkusMain[m
[36m@@ -42,181 +44,133 @@[m [mpublic class Main implements QuarkusApplication {[m
 [m
     @Override[m
     public int run(String... args) throws Exception {[m
[31m-        // ========================================[m
[31m-        // CRUD PEDIDO[m
[31m-        // ========================================[m
[31m-[m
[31m-        System.out.println("\n========== PEDIDO ==========");[m
[31m-[m
[31m-        // CREATE[m
[31m-        Pedido pedido = new Pedido();[m
[31m-        pedido.setProducto("Computadora");[m
[31m-        pedido.setPrecio(500.0);[m
[31m-        pedido.setFecha(LocalDateTime.now());[m
[31m-[m
[31m-        this.pedidoService.guardar(pedido);[m
[31m-        Integer idPedido = pedido.getId();[m
[31m-[m
[31m-        System.out.println("Pedido guardado: " + pedido);[m
[31m-[m
[31m-        // READ[m
[31m-        Pedido pedido1 = this.pedidoService.buscarPorId(idPedido);[m
[31m-        System.out.println("Pedido encontrado: " + pedido1);[m
[31m-[m
[31m-        // UPDATE[m
[31m-        pedido.setPrecio(600.0);[m
[31m-        this.pedidoService.actualizar(pedido);[m
[31m-[m
[31m-        Pedido pedido2 = this.pedidoService.buscarPorId(idPedido);[m
[31m-        System.out.println("Pedido actualizado: " + pedido2);[m
[31m-[m
[31m-        // DELETE[m
[31m-        // this.pedidoService.eliminar(idPedido);[m
[31m-        // System.out.println("Pedido eliminado");[m
[31m-[m
[31m-        // ========================================[m
[31m-        // CRUD CLIENTE[m
[31m-        // ========================================[m
[31m-[m
[31m-        System.out.println("\n========== CLIENTE ==========");[m
[31m-[m
[31m-        // CREATE[m
[31m-        Cliente cliente = new Cliente();[m
[31m-        cliente.setNombre("Juan");[m
[31m-        cliente.setApellido("Perez");[m
[31m-        cliente.setCorreo("juan@gmail.com");[m
[31m-        cliente.setTelefono("0991234567");[m
[31m-[m
[31m-        this.clienteService.guardar(cliente);[m
[31m-        Integer idCliente = cliente.getId();[m
[31m-[m
[31m-        System.out.println("Cliente guardado: " + cliente);[m
[31m-[m
[31m-        // READ[m
[31m-        Cliente cliente1 = this.clienteService.buscarPorId(idCliente);[m
[31m-        System.out.println("Cliente encontrado: " + cliente1);[m
[31m-[m
[31m-        // UPDATE[m
[31m-        cliente.setNombre("Carlos");[m
[31m-        cliente.setCorreo("carlos@gmail.com");[m
 [m
[31m-        this.clienteService.actualizar(cliente);[m
[32m+[m[32m        // =====================================[m
[32m+[m[32m        // PEDIDO[m
[32m+[m[32m        // =====================================[m
 [m
[31m-        Cliente cliente2 = this.clienteService.buscarPorId(idCliente);[m
[31m-        System.out.println("Cliente actualizado: " + cliente2);[m
[32m+[m[32m        // Read by number[m
[32m+[m[32m        System.out.println("\n--- PEDIDO POR NUMERO ---");[m
 [m
[31m-        // DELETE[m
[31m-        // this.clienteService.eliminar(idCliente);[m
[31m-        // System.out.println("Cliente eliminado");[m
[32m+[m[32m        Optional<Pedido> pedido =[m
[32m+[m[32m                this.pedidoService.readByNumber("PED-001");[m
 [m
[31m-        // ========================================[m
[31m-        // CRUD DETALLE PEDIDO[m
[31m-        // ========================================[m
[32m+[m[32m        if (pedido.isPresent()) {[m
[32m+[m[32m            System.out.println(pedido.get());[m
[32m+[m[32m        } else {[m
[32m+[m[32m            System.out.println("Pedido no encontrado");[m
[32m+[m[32m        }[m
 [m
[31m-        System.out.println("\n========== DETALLE PEDIDO ==========");[m
[32m+[m[32m        // Read all[m
[32m+[m[32m        System.out.println("\n--- TODOS LOS PEDIDOS ---");[m
 [m
[31m-        // CREATE[m
[31m-        DetallePedido detallePedido = new DetallePedido();[m
[31m-        detallePedido.setCantidad(2);[m
[31m-        detallePedido.setPrecioUnitario(50.0);[m
[31m-        detallePedido.setSubtotal(100.0);[m
[31m-        detallePedido.setDescripcion("Teclados");[m
[32m+[m[32m        List<Pedido> pedidos = this.pedidoService.readAll();[m
 [m
[31m-        this.detallePedidoService.guardar(detallePedido);[m
[31m-        Integer idDetalle = detallePedido.getId();[m
[32m+[m[32m        for (Pedido p : pedidos) {[m
[32m+[m[32m            System.out.println(p);[m
[32m+[m[32m        }[m
 [m
[31m-        System.out.println("Detalle guardado: " + detallePedido);[m
[32m+[m[32m        // =====================================[m
[32m+[m[32m        // CLIENTE[m
[32m+[m[32m        // =====================================[m
 [m
[31m-        // READ[m
[31m-        DetallePedido detalle1 = this.detallePedidoService.buscarPorId(idDetalle);[m
[32m+[m[32m        // Read by name[m
[32m+[m[32m        System.out.println("\n--- CLIENTE POR NOMBRE ---");[m
 [m
[31m-        System.out.println("Detalle encontrado: " + detalle1);[m
[32m+[m[32m        Optional<Cliente> cliente =[m
[32m+[m[32m                this.clienteService.readByName("Juan");[m
 [m
[31m-        // UPDATE[m
[31m-        detallePedido.setCantidad(4);[m
[31m-        detallePedido.setSubtotal(200.0);[m
[32m+[m[32m        if (cliente.isPresent()) {[m
[32m+[m[32m            System.out.println(cliente.get());[m
[32m+[m[32m        } else {[m
[32m+[m[32m            System.out.println("Cliente no encontrado");[m
[32m+[m[32m        }[m
 [m
[31m-        this.detallePedidoService.actualizar(detallePedido);[m
[32m+[m[32m        // Read all[m
[32m+[m[32m        System.out.println("\n--- TODOS LOS CLIENTES ---");[m
 [m
[31m-        DetallePedido detalle2 = this.detallePedidoService.buscarPorId(idDetalle);[m
[32m+[m[32m        List<Cliente> clientes = this.clienteService.readAll();[m
 [m
[31m-        System.out.println("Detalle actualizado: " + detalle2);[m
[32m+[m[32m        for (Cliente c : clientes) {[m
[32m+[m[32m            System.out.println(c);[m
[32m+[m[32m        }[m
 [m
[31m-        // DELETE[m
[31m-        // this.detallePedidoService.eliminar(idDetalle);[m
[31m-        // System.out.println("Detalle eliminado");[m
[32m+[m[32m        // =====================================[m
[32m+[m[32m        // DETALLE PEDIDO[m
[32m+[m[32m        // =====================================[m
 [m
[31m-        // ========================================[m
[31m-        // CRUD FACTURA[m
[31m-        // ========================================[m
[32m+[m[32m        // Read by description[m
[32m+[m[32m        System.out.println("\n--- DETALLE POR DESCRIPCION ---");[m
 [m
[31m-        System.out.println("\n========== FACTURA ==========");[m
[32m+[m[32m        Optional<DetallePedido> detallePedido =[m
[32m+[m[32m                this.detallePedidoService.readByDescription("Computadora");[m
 [m
[31m-        // CREATE[m
[31m-        Factura factura = new Factura();[m
[31m-        factura.setNumeroFactura("FAC-001");[m
[31m-        factura.setFechaEmision(LocalDate.now().toString());[m
[31m-        factura.setTotal(150.0);[m
[31m-        factura.setEstado("PENDIENTE");[m
[32m+[m[32m        if (detallePedido.isPresent()) {[m
[32m+[m[32m            System.out.println(detallePedido.get());[m
[32m+[m[32m        } else {[m
[32m+[m[32m            System.out.println("Detalle de pedido no encontrado");[m
[32m+[m[32m        }[m
 [m
[31m-        this.facturaService.guardar(factura);[m
[31m-        Integer idFactura = factura.getId();[m
[32m+[m[32m        // Read all[m
[32m+[m[32m        System.out.println("\n--- TODOS LOS DETALLES ---");[m
 [m
[31m-        System.out.println("Factura guardada: " + factura);[m
[32m+[m[32m        List<DetallePedido> detalles =[m
[32m+[m[32m                this.detallePedidoService.readAll();[m
 [m
[31m-        // READ[m
[31m-        Factura factura1 = this.facturaService.buscarPorId(idFactura);[m
[31m-        System.out.println("Factura encontrada: " + factura1);[m
[32m+[m[32m        for (DetallePedido d : detalles) {[m
[32m+[m[32m            System.out.println(d);[m
[32m+[m[32m        }[m
 [m
[31m-        // UPDATE[m
[31m-        factura.setTotal(200.0);[m
[31m-        factura.setEstado("PAGADA");[m
[32m+[m[32m        // =====================================[m
[32m+[m[32m        // FACTURA[m
[32m+[m[32m        // =====================================[m
 [m
[31m-        this.facturaService.actualizar(factura);[m
[32m+[m[32m        // Read by number[m
[32m+[m[32m        System.out.println("\n--- FACTURA POR NUMERO ---");[m
 [m
[31m-        Factura factura2 = this.facturaService.buscarPorId(idFactura);[m
[31m-        System.out.println("Factura actualizada: " + factura2);[m
[32m+[m[32m        Optional<Factura> factura =[m
[32m+[m[32m                this.facturaService.readByNumber("FAC-001");[m
 [m
[31m-        // DELETE[m
[31m-        // this.facturaService.eliminar(idFactura);[m
[31m-        // System.out.println("Factura eliminada");[m
[32m+[m[32m        if (factura.isPresent()) {[m
[32m+[m[32m            System.out.println(factura.get());[m
[32m+[m[32m        } else {[m
[32m+[m[32m            System.out.println("Factura no encontrada");[m
[32m+[m[32m        }[m
 [m
[31m-        // ========================================[m
[31m-        // CRUD VENTA[m
[31m-        // ========================================[m
[32m+[m[32m        // Read all[m
[32m+[m[32m        System.out.println("\n--- TODAS LAS FACTURAS ---");[m
 [m
[31m-        System.out.println("\n========== VENTA ==========");[m
[32m+[m[32m        List<Factura> facturas = this.facturaService.readAll();[m
 [m
[31m-        // CREATE[m
[31m-        Venta venta = new Venta();[m
[31m-        venta.setFecha(LocalDate.now().toString());[m
[31m-        venta.setTotal(150.0);[m
[31m-        venta.setMetodoPago("EFECTIVO");[m
[31m-        venta.setEstado("PENDIENTE");[m
[32m+[m[32m        for (Factura f : facturas) {[m
[32m+[m[32m            System.out.println(f);[m
[32m+[m[32m        }[m
 [m
[31m-        this.ventaService.guardar(venta);[m
[31m-        Integer idVenta = venta.getId();[m
[32m+[m[32m        // =====================================[m
[32m+[m[32m        // VENTA[m
[32m+[m[32m        // =====================================[m
 [m
[31m-        System.out.println("Venta guardada: " + venta);[m
[32m+[m[32m        // Read by date[m
[32m+[m[32m        System.out.println("\n--- VENTA POR FECHA ---");[m
 [m
[31m-        // READ[m
[31m-        Venta venta1 = this.ventaService.buscarPorId(idVenta);[m
[31m-        System.out.println("Venta encontrada: " + venta1);[m
[32m+[m[32m        Optional<Venta> venta =[m
[32m+[m[32m                this.ventaService.readByDate("2026-11-30");[m
 [m
[31m-        // UPDATE[m
[31m-        venta.setTotal(250.0);[m
[31m-        venta.setMetodoPago("TARJETA");[m
[31m-        venta.setEstado("COMPLETADA");[m
[32m+[m[32m        if (venta.isPresent()) {[m
[32m+[m[32m            System.out.println(venta.get());[m
[32m+[m[32m        } else {[m
[32m+[m[32m            System.out.println("Venta no encontrada");[m
[32m+[m[32m        }[m
 [m
[31m-        this.ventaService.actualizar(venta);[m
[32m+[m[32m        // Read all[m
[32m+[m[32m        System.out.println("\n--- TODAS LAS VENTAS ---");[m
 [m
[31m-        Venta venta2 = this.ventaService.buscarPorId(idVenta);[m
[31m-        System.out.println("Venta actualizada: " + venta2);[m
[32m+[m[32m        List<Venta> ventas = this.ventaService.readAll();[m
 [m
[31m-        // DELETE[m
[31m-        // this.ventaService.eliminar(idVenta);[m
[31m-        // System.out.println("Venta eliminada");[m
[32m+[m[32m        for (Venta v : ventas) {[m
[32m+[m[32m            System.out.println(v);[m
[32m+[m[32m        }[m
 [m
         return 0;[m
     }[m
[31m-}[m
[32m+[m[32m}[m
\ No newline at end of file[m
[1mdiff --git a/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/ClienteService.java b/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/ClienteService.java[m
[1mindex 3a06562..ab6539f 100644[m
[1m--- a/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/ClienteService.java[m
[1m+++ b/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/ClienteService.java[m
[36m@@ -1,5 +1,8 @@[m
 package uce.edu.ec.pa.grupo.u2.pedidos.application;[m
 [m
[32m+[m[32mimport java.util.List;[m
[32m+[m[32mimport java.util.Optional;[m
[32m+[m
 import jakarta.enterprise.context.ApplicationScoped;[m
 import jakarta.inject.Inject;[m
 import jakarta.transaction.Transactional;[m
[36m@@ -21,6 +24,16 @@[m [mpublic class ClienteService {[m
         return this.clienteRepository.read(id);[m
     }[m
 [m
[32m+[m[32m    // Read by name[m
[32m+[m[32m    public Optional<Cliente> readByName(String nombre) {[m
[32m+[m[32m        return this.clienteRepository.readByName(nombre);[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    // Read all[m
[32m+[m[32m    public List<Cliente> readAll() {[m
[32m+[m[32m        return this.clienteRepository.readAll();[m
[32m+[m[32m    }[m
[32m+[m
     public void actualizar(Cliente cliente) {[m
         this.clienteRepository.update(cliente);[m
     }[m
[1mdiff --git a/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/DetallePedidoService.java b/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/DetallePedidoService.java[m
[1mindex 727ff2e..a68d426 100644[m
[1m--- a/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/DetallePedidoService.java[m
[1m+++ b/src/main/java/uce/edu/ec/pa/grupo/u2/pedidos/application/DetallePedidoService.java[m
[36m@@ -1,5 +1,8 @@[m
 package uce.edu.ec.pa.grupo.u2.pedidos.application;[m
 [m
[32m+[m[32mimport java.util.List;[m
[32m+[m[32mimport java.util.Optional;[m
[32m+[m
 import jakarta.enterprise.context.ApplicationScoped;[m
 import jakarta.inject.Inject;[m
 import jakarta.transaction.Transactional;[m
[36m@@ -21,6 +24,16 @@[m [mpublic class DetallePedidoService {[m
         return this.detallePedidoRepository.read(id);[m
     }[m
 [m
[32m+[m[32m    // Read by description[m
[32m+[m[32m    public Optional<DetallePedido> readByDescription(String descripcion) {[m
[32m+[m[32m        return this.detallePedidoReposito