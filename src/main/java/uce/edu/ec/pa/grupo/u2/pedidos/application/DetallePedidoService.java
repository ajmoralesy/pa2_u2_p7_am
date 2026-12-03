package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;

@ApplicationScoped
@Transactional
public class DetallePedidoService {

    @Inject
    private DetallePedidoRepository detallePedidoRepository;

    public void guardar(DetallePedido detallePedido) {
        this.detallePedidoRepository.create(detallePedido);
    }

    public DetallePedido buscarPorId(Integer id) {
        return this.detallePedidoRepository.read(id);
    }

    // Read by description
    public Optional<DetallePedido> readByDescription(String descripcion) {
        return this.detallePedidoRepository.readByDescription(descripcion);
    }

    // Read all
    public List<DetallePedido> readAll() {
        return this.detallePedidoRepository.readAll();
    }

    // Read by description con Native Query
    public Optional<DetallePedido> readByDescriptionNative(String descripcion) {
        return this.detallePedidoRepository.readByDescriptionNative(descripcion);
    }

    // Read all con Native Query
    public List<DetallePedido> readAllNative() {
        return this.detallePedidoRepository.readAllNative();
    }

    // Read by description con Named Query
    public Optional<DetallePedido> readByDescriptionNamed(String descripcion) {
        return this.detallePedidoRepository.readByDescriptionNamed(descripcion);
    }

    // Read all con Named Query
    public List<DetallePedido> readAllNamed() {
        return this.detallePedidoRepository.readAllNamed();
    }

    // Read by description con named native query
    public Optional<DetallePedido> readByDescriptionNamedNative(String descripcion) {
        return this.detallePedidoRepository.readByDescriptionNamedNative(descripcion);
    }

    // Read all con named native query
    public List<DetallePedido> readAllNamedNative() {
        return this.detallePedidoRepository.readAllNamedNative();
    }

    public void actualizar(DetallePedido detallePedido) {
        this.detallePedidoRepository.update(detallePedido);
    }

    public void eliminar(Integer id) {
        this.detallePedidoRepository.delete(id);
    }
}