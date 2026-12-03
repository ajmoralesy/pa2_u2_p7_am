package uce.edu.ec.pa.grupo.u2;

import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

import uce.edu.ec.pa.grupo.u2.pedidos.application.ClienteService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.DetallePedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.EnvioService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.FacturaService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.PedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.VentaService;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;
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

                // Named Native Query Pedido
                System.out.println("\nPedido por numero");
                Optional<Pedido> pedidoByNumberNamedNative = this.pedidoService.buscarPorNumeroNamedNative("001");
                pedidoByNumberNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Pedido no encontrado"));

                System.out.println("\nPedido por producto");
                Optional<Pedido> pedidoByProductNamedNative = this.pedidoService
                                .buscarPorProductoNamedNative("Computadora");
                pedidoByProductNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Pedido no encontrado"));

                // Named Native Query Cliente
                System.out.println("\nCliente por nombre");
                Optional<Cliente> clienteByNameNamedNative = this.clienteService.readByNameNamedNative("Carlos");
                clienteByNameNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Cliente no encontrado"));

                System.out.println("\nTodos los clientes");
                List<Cliente> clientesNamedNative = this.clienteService.readAllNamedNative();
                clientesNamedNative.forEach(System.out::println);

                // Named Native Query DetallePedido
                System.out.println("\nDetalle por descripcion");
                Optional<DetallePedido> detalleByDescriptionNamedNative = this.detallePedidoService
                                .readByDescriptionNamedNative("Teclados");
                detalleByDescriptionNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Detalle no encontrado"));

                System.out.println("\nTodos los detalles");
                List<DetallePedido> detallesNamedNative = this.detallePedidoService.readAllNamedNative();
                detallesNamedNative.forEach(System.out::println);

                // Named Native Query Envio
                System.out.println("\nEnvio por codigo");
                Optional<Envio> envioByCodigoNamedNative = this.envioService.readByCodigoNamedNative("ENV-001");
                envioByCodigoNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Envio no encontrado"));

                System.out.println("\nTodos los envios");
                List<Envio> enviosNamedNative = this.envioService.readAllNamedNative();
                enviosNamedNative.forEach(System.out::println);

                // Named Native Query Factura
                System.out.println("\nFactura por numero");
                Optional<Factura> facturaByNumberNamedNative = this.facturaService.readByNumberNamedNative("FAC-001");
                facturaByNumberNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Factura no encontrada"));

                System.out.println("\nTodas las facturas");
                List<Factura> facturasNamedNative = this.facturaService.readAllNamedNative();
                facturasNamedNative.forEach(System.out::println);

                // Named Native Query Venta
                System.out.println("\nVenta por fecha");
                Optional<Venta> ventaByDateNamedNative = this.ventaService.readByDateNamedNative("2026-12-01");
                ventaByDateNamedNative.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Venta no encontrada"));

                System.out.println("\nTodas las ventas");
                List<Venta> ventasNamedNative = this.ventaService.readAllNamedNative();
                ventasNamedNative.forEach(System.out::println);

                return 0;
        }
}