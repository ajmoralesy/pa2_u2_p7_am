package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido) {
        this.pedidoRepository.create(pedido);
    }

    public Pedido buscarPorId(Integer id) {
        return this.pedidoRepository.read(id);
    }

    // Read by number
    public Optional<Pedido> readByNumber(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    // Read all
    public List<Pedido> readAll() {
        return this.pedidoRepository.readAll();
    }

    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pedidoRepository.readByNumberNative(numero);
    }

    public List<Pedido> buscarTodosNative() {
        return this.pedidoRepository.readAllNative();
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepository.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.pedidoRepository.readByProductNamed(producto);
    }

    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }
}