package uce.edu.ec.pa.grupo.u2;

import java.util.List;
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

        // READ (buscar)
        Optional<Pedido> pedido = this.pedidoService.buscarPorId(100);
        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // READ By Number

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-0001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }
        // Buscar todos con JPQL
        System.out.println("=== READ ALL ===");
        this.pedidoService.buscarTodos()
                .forEach(System.out::println);

        // READ By Number Native
        System.out.println("=== BUSCAR POR NUMERO NATIVE ===");
        Optional<Pedido> pedidoNative = this.pedidoService.buscarPorNumeroNative("001");
        pedidoNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Pedido no encontrado"));

        // Buscar todos con SQL nativo
        System.out.println("=== TODOS LOS PEDIDOS NATIVE ===");
        List<Pedido> pedidosNative = this.pedidoService.buscarTodosNative();
        pedidosNative.forEach(System.out::println);
        
        return 0;
    }
}
