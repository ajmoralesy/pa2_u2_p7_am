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

                // Named Query Pedido
                System.out.println("\nPedido por numero");
                Optional<Pedido> pedidoByNumberNamed = this.pedidoService.buscarPorNumeroNamed("001");
                pedidoByNumberNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Pedido no encontrado"));

                System.out.println("\nPedido por producto");
                Optional<Pedido> pedidoByProductNamed = this.pedidoService.buscarPorProductoNamed("Computadora");
                pedidoByProductNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Pedido no encontrado"));

                // Named Query Cliente
                System.out.println("\nCliente por nombre");
                Optional<Cliente> clienteByNameNamed = this.clienteService.readByNameNamed("Carlos");
                clienteByNameNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Cliente no encontrado"));

                System.out.println("\nTodos los clientes");
                List<Cliente> clientesNamed = this.clienteService.readAllNamed();
                clientesNamed.forEach(System.out::println);

                // Named Query DetallePedido
                System.out.println("\nDetalle por descripcion");
                Optional<DetallePedido> detalleByDescriptionNamed = this.detallePedidoService
                                .readByDescriptionNamed("Teclados");
                detalleByDescriptionNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Detalle no encontrado"));

                System.out.println("\nTodos los detalles");
                List<DetallePedido> detallesNamed = this.detallePedidoService.readAllNamed();
                detallesNamed.forEach(System.out::println);

                // Named Query Factura
                System.out.println("\nFactura por numero");
                Optional<Factura> facturaByNumberNamed = this.facturaService.readByNumberNamed("FAC-001");
                facturaByNumberNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Factura no encontrada"));

                System.out.println("\nTodas las facturas");
                List<Factura> facturasNamed = this.facturaService.readAllNamed();
                facturasNamed.forEach(System.out::println);

                // Named Query Venta
                System.out.println("\nVenta por fecha");
                Optional<Venta> ventaByDateNamed = this.ventaService.readByDateNamed("2026-12-01");
                ventaByDateNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Venta no encontrada"));

                System.out.println("\nTodas las ventas");
                List<Venta> ventasNamed = this.ventaService.readAllNamed();
                ventasNamed.forEach(System.out::println);

                // Named Query Envio
                System.out.println("\nEnvio por codigo");
                Optional<Envio> envioByCodigoNamed = this.envioService.readByCodigoNamed("ENV-001");
                envioByCodigoNamed.ifPresentOrElse(System.out::println,
                                () -> System.out.println("Envio no encontrado"));

                System.out.println("\nTodos los envios");
                List<Envio> enviosNamed = this.envioService.readAllNamed();
                enviosNamed.forEach(System.out::println);

                return 0;
        }
}