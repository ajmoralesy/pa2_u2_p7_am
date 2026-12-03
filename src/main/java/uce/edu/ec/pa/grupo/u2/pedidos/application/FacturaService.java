package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepository facturaRepository;

    public void guardar(Factura factura) {
        this.facturaRepository.create(factura);
    }

    public Factura buscarPorId(Integer id) {
        return this.facturaRepository.read(id);
    }

    // Read by number
    public Optional<Factura> readByNumber(String numeroFactura) {
        return this.facturaRepository.readByNumber(numeroFactura);
    }

    // Read all
    public List<Factura> readAll() {
        return this.facturaRepository.readAll();
    }

    // Read by number con Native Query
    public Optional<Factura> readByNumberNative(String numeroFactura) {
        return this.facturaRepository.readByNumberNative(numeroFactura);
    }

    // Read all con Native Query
    public List<Factura> readAllNative() {
        return this.facturaRepository.readAllNative();
    }

    // Read by number con Named Query
    public Optional<Factura> readByNumberNamed(String numero) {
        return this.facturaRepository.readByNumberNamed(numero);
    }

    // Read all con Named Query
    public List<Factura> readAllNamed() {
        return this.facturaRepository.readAllNamed();
    }

    // Read by number con named native query
    public Optional<Factura> readByNumberNamedNative(String numero) {
        return this.facturaRepository.readByNumberNamedNative(numero);
    }

    // Read all con named native query
    public List<Factura> readAllNamedNative() {
        return this.facturaRepository.readAllNamedNative();
    }

    public void actualizar(Factura factura) {
        this.facturaRepository.update(factura);
    }

    public void eliminar(Integer id) {
        this.facturaRepository.delete(id);
    }
}