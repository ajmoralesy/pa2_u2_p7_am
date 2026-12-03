package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;

public interface DetallePedidoRepository {

    // Create
    public void create(DetallePedido detallePedido);

    // Read
    public DetallePedido read(Integer id);

    // Read by description
    public Optional<DetallePedido> readByDescription(String descripcion);

    // Read all
    public List<DetallePedido> readAll();

    // Read by description con Native Query
    public Optional<DetallePedido> readByDescriptionNative(String descripcion);

    // Read all con Native Query
    public List<DetallePedido> readAllNative();

    // Read by description con Named Query
    public Optional<DetallePedido> readByDescriptionNamed(String descripcion);

    // Read all con Named Query
    public List<DetallePedido> readAllNamed();

    // Read by description con named native query
    public Optional<DetallePedido> readByDescriptionNamedNative(String descripcion);

    // Read all con named native query
    public List<DetallePedido> readAllNamedNative();

    // Update
    public void update(DetallePedido detallePedido);

    // Delete
    public void delete(Integer id);
}