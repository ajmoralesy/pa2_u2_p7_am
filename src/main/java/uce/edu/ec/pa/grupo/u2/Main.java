package uce.edu.ec.pa.grupo.u2;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

import uce.edu.ec.pa.grupo.u2.pedidos.application.EnvioService;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private EnvioService envioService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        // ========================================
        // CRUD ENVIO
        // ========================================

        System.out.println("\n========== ENVIO ==========");

        // CREATE
        Envio envio = new Envio();
        envio.setCodigo("ENV-001");
        envio.setDireccion("Quito, Alangasi");
        envio.setFechaEnvio(LocalDate.now());
        envio.setCosto(new BigDecimal("5.00"));
        envio.setEstado("PENDIENTE");

        this.envioService.guardar(envio);
        Integer idEnvio = envio.getId();

        System.out.println("Envio guardado: " + envio);

        // READ
        Envio envio1 = this.envioService.buscarPorId(idEnvio)
                .orElse(null);

        System.out.println("Envio encontrado: " + envio1);

        // UPDATE
        envio.setCosto(new BigDecimal("7.50"));
        envio.setEstado("ENTREGADO");

        this.envioService.actualizar(envio);

        Envio envio2 = this.envioService.buscarPorId(idEnvio)
                .orElse(null);

        System.out.println("Envio actualizado: " + envio2);

        // DELETE
        // this.envioService.eliminar(idEnvio);
        // System.out.println("Envio eliminado");

        return 0;
    }
}