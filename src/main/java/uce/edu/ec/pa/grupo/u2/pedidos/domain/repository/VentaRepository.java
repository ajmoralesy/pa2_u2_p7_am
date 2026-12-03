package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Venta;

public interface VentaRepository {

    // Create
    public void create(Venta venta);

    // Read
    public Venta read(Integer id);

    // Read by date
    public Optional<Venta> readByDate(String fecha);

    // Read all
    public List<Venta> readAll();

    // Read by date con Native Query
    public Optional<Venta> readByDateNative(String fecha);

    // Read all con Native Query
    public List<Venta> readAllNative();

    // Read by date con Named Query
    public Optional<Venta> readByDateNamed(String fecha);

    // Read all con Named Query
    public List<Venta> readAllNamed();

    // Read by date con named native query
    public Optional<Venta> readByDateNamedNative(String fecha);

    // Read all con named native query
    public List<Venta> readAllNamedNative();

    // Update
    public void update(Venta venta);

    // Delete
    public void delete(Integer id);
}