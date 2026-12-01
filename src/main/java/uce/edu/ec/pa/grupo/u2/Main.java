package uce.edu.ec.pa.grupo.u2;

import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.pa.grupo.u2.pedidos.application.PedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        /*
         * Optional<Pedido> pedidoByNumberNamed =
         * this.pedidoService.buscarPorNumeroNamed("001");
         * pedidoByNumberNamed.ifPresentOrElse(
         * System.out::println,
         * () -> System.out.println("Pedido no encontrado"));
         * ;
         * 
         * Optional<Pedido> pedidoByProductNamed =
         * this.pedidoService.buscarPorProductoNamed("Mouse");
         * pedidoByProductNamed.ifPresentOrElse(
         * System.out::println,
         * () -> System.out.println("Pedido no encontrado"));
         * ;
         */
        Optional<Pedido> pedidoByNumberNamedNative = this.pedidoService.buscarPorNumeroNamedNative("001");
        pedidoByNumberNamedNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Pedido no encontrado"));
        System.out.println("=================================================");
        Optional<Pedido> pedidoByProductNamedNative = this.pedidoService.buscarPorProductoNamedNative("Mouse");
        pedidoByProductNamedNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Pedido no encontrado"));

        return 0;
    }
}
