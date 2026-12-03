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
       // Optional<Pedido> pedidoByNumberCriteria = this.pedidoService.buscarPorNumeroCriteria("001");
       //pedidoByNumberCriteria.ifPresentOrElse(System.out::println,() -> System.out.println("Pedido no encontrado"));

       List<Pedido> pedidosFiltrados = this.pedidoService.buscarTodosFiltro("001", "Computadora", 10.0);
       pedidosFiltrados.forEach(System.out::println);
        return 0;
    }
}
