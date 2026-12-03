package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    // Create
    public void create(Pedido pedido);

    // Read
    public Optional<Pedido> read(Integer id);

    // Read by number
    public Optional<Pedido> readByNumber(String numero);

    // Read all
    public List<Pedido> readAll();

    // Read by number con native query
    public Optional<Pedido> readByNumberNative(String numero);

    // Read all con native query
    public List<Pedido> readAllNative();

    // Read by number con named query
    public Optional<Pedido> readByNumberNamed(String numero);

    // Read by product con named query
    public Optional<Pedido> readByProductNamed(String producto);

    // Read by number con named native query
    public Optional<Pedido> readByNumberNamedNative(String numero);

    // Read by product con named native query
    public Optional<Pedido> readByProductNamedNative(String producto);

    // Read by number con named query
    public Optional<Pedido> readByNumberCriteria(String numeroProducto);

    // Read all con filtro
    public List<Pedido> readAllFiltro(String numero, String producto, Double precioMinimo);

    // Update
    public void update(Pedido pedido);

    // Delete
    public void delete(Integer id);

}