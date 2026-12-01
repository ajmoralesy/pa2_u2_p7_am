package uce.edu.ec.pa.grupo.u2;

import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

import uce.edu.ec.pa.grupo.u2.pedidos.application.PedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.ClienteService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.DetallePedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.EnvioService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.FacturaService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.VentaService;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Venta;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private DetallePedidoService detallePedidoService;

    @Inject
    private FacturaService facturaService;

    @Inject
    private VentaService ventaService;
    @Inject
    private EnvioService envioService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        // =====================================
        // PEDIDO
        // =====================================

        // Read by number
        System.out.println("\n--- PEDIDO POR NUMERO ---");

        Optional<Pedido> pedido = this.pedidoService.readByNumber("PED-001");

        if (pedido.isPresent()) {
            System.out.println(pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // Read all
        System.out.println("\n--- TODOS LOS PEDIDOS ---");

        List<Pedido> pedidos = this.pedidoService.readAll();

        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        // =====================================
        // CLIENTE
        // =====================================

        // Read by name
        System.out.println("\n--- CLIENTE POR NOMBRE ---");

        Optional<Cliente> cliente = this.clienteService.readByName("Juan");

        if (cliente.isPresent()) {
            System.out.println(cliente.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        // Read all
        System.out.println("\n--- TODOS LOS CLIENTES ---");

        List<Cliente> clientes = this.clienteService.readAll();

        for (Cliente c : clientes) {
            System.out.println(c);
        }

        // =====================================
        // DETALLE PEDIDO
        // =====================================

        // Read by description
        System.out.println("\n--- DETALLE POR DESCRIPCION ---");

        Optional<DetallePedido> detallePedido = this.detallePedidoService.readByDescription("Computadora");

        if (detallePedido.isPresent()) {
            System.out.println(detallePedido.get());
        } else {
            System.out.println("Detalle de pedido no encontrado");
        }

        // Read all
        System.out.println("\n--- TODOS LOS DETALLES ---");

        List<DetallePedido> detalles = this.detallePedidoService.readAll();

        for (DetallePedido d : detalles) {
            System.out.println(d);
        }

        // =====================================
        // FACTURA
        // =====================================

        // Read by number
        System.out.println("\n--- FACTURA POR NUMERO ---");

        Optional<Factura> factura = this.facturaService.readByNumber("FAC-001");

        if (factura.isPresent()) {
            System.out.println(factura.get());
        } else {
            System.out.println("Factura no encontrada");
        }

        // Read all
        System.out.println("\n--- TODAS LAS FACTURAS ---");

        List<Factura> facturas = this.facturaService.readAll();

        for (Factura f : facturas) {
            System.out.println(f);
        }

        // =====================================
        // VENTA
        // =====================================

        // Read by date
        System.out.println("\n--- VENTA POR FECHA ---");

        Optional<Venta> venta = this.ventaService.readByDate("2026-11-30");

        if (venta.isPresent()) {
            System.out.println(venta.get());
        } else {
            System.out.println("Venta no encontrada");
        }

        // Read all
        System.out.println("\n--- TODAS LAS VENTAS ---");

        List<Venta> ventas = this.ventaService.readAll();

        for (Venta v : ventas) {
            System.out.println(v);
        }
        // ========================================
        // READ BY CODIGO 
        // ========================================

        System.out.println("\n===== BUSCAR POR CODIGO =====");

        Optional<Envio> envio = this.envioService.buscarPorCodigo("ENV-001");

        if (envio.isPresent()) {
            System.out.println(envio.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        // ========================================
        // READ ALL 
        // ========================================

        System.out.println("\n===== TODOS LOS ENVIOS =====");

        List<Envio> envios = this.envioService.buscarTodos();

        for (Envio e : envios) {
            System.out.println(e);
        }

        return 0;
    }
}