package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Venta;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.VentaRepository;

@ApplicationScoped
@Transactional
public class VentaService {

    @Inject
    private VentaRepository ventaRepository;

    public void guardar(Venta venta) {
        this.ventaRepository.create(venta);
    }

    public Venta buscarPorId(Integer id) {
        return this.ventaRepository.read(id);
    }

    // Read by date
    public Optional<Venta> readByDate(String fecha) {
        return this.ventaRepository.readByDate(fecha);
    }

    // Read all
    public List<Venta> readAll() {
        return this.ventaRepository.readAll();
    }

    // Read by date con Native Query
    public Optional<Venta> readByDateNative(String fecha) {
        return this.ventaRepository.readByDateNative(fecha);
    }

    // Read all con Native Query
    public List<Venta> readAllNative() {
        return this.ventaRepository.readAllNative();
    }

    // Read by date con Named Query
    public Optional<Venta> readByDateNamed(String fecha) {
        return this.ventaRepository.readByDateNamed(fecha);
    }

    // Read all con Named Query
    public List<Venta> readAllNamed() {
        return this.ventaRepository.readAllNamed();
    }

    // Read by date con named native query
    public Optional<Venta> readByDateNamedNative(String fecha) {
        return this.ventaRepository.readByDateNamedNative(fecha);
    }

    // Read all con named native query
    public List<Venta> readAllNamedNative() {
        return this.ventaRepository.readAllNamedNative();
    }

    public void actualizar(Venta venta) {
        this.ventaRepository.update(venta);
    }

    public void eliminar(Integer id) {
        this.ventaRepository.delete(id);
    }
}