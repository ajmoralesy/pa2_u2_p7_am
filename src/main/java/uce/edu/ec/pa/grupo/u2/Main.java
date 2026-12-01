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
        // ==================== PEDIDO ====================

        // READ By Number Native
        System.out.println("=== BUSCAR PEDIDO POR NUMERO NATIVE ===");
        Optional<Pedido> pedidoNative = this.pedidoService.buscarPorNumeroNative("001");
        pedidoNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Pedido no encontrado"));

        // Buscar todos con SQL nativo
        System.out.println("=== TODOS LOS PEDIDOS NATIVE ===");
        List<Pedido> pedidosNative = this.pedidoService.buscarTodosNative();
        pedidosNative.forEach(System.out::println);

        // ==================== CLIENTE ====================

        // READ By Name Native
        System.out.println("=== BUSCAR CLIENTE POR NOMBRE NATIVE ===");
        Optional<Cliente> clienteNative = this.clienteService.readByNameNative("Juan");
        clienteNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Cliente no encontrado"));

        // Buscar todos con SQL nativo
        System.out.println("=== TODOS LOS CLIENTES NATIVE ===");
        List<Cliente> clientesNative = this.clienteService.readAllNative();
        clientesNative.forEach(System.out::println);

        // ==================== DETALLE PEDIDO ====================

        // READ By Description Native
        System.out.println("=== BUSCAR DETALLE POR DESCRIPCION NATIVE ===");
        Optional<DetallePedido> detalleNative = this.detallePedidoService.readByDescriptionNative("Computadora");
        detalleNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Detalle de pedido no encontrado"));

        // Buscar todos con SQL nativo
        System.out.println("=== TODOS LOS DETALLES DE PEDIDO NATIVE ===");
        List<DetallePedido> detallesNative = this.detallePedidoService.readAllNative();
        detallesNative.forEach(System.out::println);

        // ==================== ENVIO ====================

        // READ By Codigo Native
        System.out.println("=== BUSCAR ENVIO POR CODIGO NATIVE ===");
        Optional<Envio> envioNative = this.envioService.readByCodigoNative("ENV001");
        envioNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Envio no encontrado"));

        // Buscar todos con SQL nativo
        System.out.println("=== TODOS LOS ENVIOS NATIVE ===");
        List<Envio> enviosNative = this.envioService.readAllNative();
        enviosNative.forEach(System.out::println);

        // ==================== FACTURA ====================

        // READ By Number Native
        System.out.println("=== BUSCAR FACTURA POR NUMERO NATIVE ===");
        Optional<Factura> facturaNative = this.facturaService.readByNumberNative("FAC001");
        facturaNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Factura no encontrada"));

        // Buscar todas con SQL nativo
        System.out.println("=== TODAS LAS FACTURAS NATIVE ===");
        List<Factura> facturasNative = this.facturaService.readAllNative();
        facturasNative.forEach(System.out::println);

        // ==================== VENTA ====================

        // READ By Date Native
        System.out.println("=== BUSCAR VENTA POR FECHA NATIVE ===");
        Optional<Venta> ventaNative = this.ventaService.readByDateNative("2026-12-01");
        ventaNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Venta no encontrada"));

        // Buscar todas con SQL nativo
        System.out.println("=== TODAS LAS VENTAS NATIVE ===");
        List<Venta> ventasNative = this.ventaService.readAllNative();
        ventasNative.forEach(System.out::println);
        return 0;
    }
}