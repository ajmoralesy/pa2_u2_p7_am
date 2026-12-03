package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {

    // Create
    public void create(Factura factura);

    // Read
    public Factura read(Integer id);

    // Read by number
    public Optional<Factura> readByNumber(String numeroFactura);

    // Read all
    public List<Factura> readAll();

    // Read by number con Native Query
    Optional<Factura> readByNumberNative(String numeroFactura);

    // Read all con Native Query
    List<Factura> readAllNative();

    // Read by number con Named Query
    public Optional<Factura> readByNumberNamed(String numero);

    // Read all con Named Query
    public List<Factura> readAllNamed();

    // Read by number con named native query
    public Optional<Factura> readByNumberNamedNative(String numero);

    // Read all con named native query
    public List<Factura> readAllNamedNative();

    // Update
    public void update(Factura factura);

    // Delete
    public void delete(Integer id);
}