package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;

@ApplicationScoped
public class FacturaRepositoryImpl implements FacturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura);
    }

    @Override
    public Factura read(Integer id) {
        return this.entityManager.find(Factura.class, id);
    }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        Factura factura = this.read(id);

        if (factura != null) {
            this.entityManager.remove(factura);
        }
    }

    @Override
    public Optional<Factura> readByNumber(String numeroFactura) {

        TypedQuery<Factura> query = this.entityManager.createQuery(
                "SELECT f FROM Factura f WHERE f.numeroFactura = :numeroVariable",
                Factura.class);

        query.setParameter("numeroVariable", numeroFactura);

        Factura factura = null;

        List<Factura> resultados = query.getResultList();

        if (!resultados.isEmpty()) {
            factura = resultados.get(0);
        }

        return Optional.ofNullable(factura);
    }

    @Override
    public List<Factura> readAll() {

        TypedQuery<Factura> query = this.entityManager.createQuery(
                "SELECT f FROM Factura f", Factura.class);

        return query.getResultList();
    }

    // Read by number con Native Query
    @Override
    public Optional<Factura> readByNumberNative(String numeroFactura) {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM factura WHERE fac_numero_factura = :numeroVariable",
                Factura.class);

        query.setParameter("numeroVariable", numeroFactura);

        return query.getResultList().stream().findFirst();
    }

    // Read all con Native Query
    @Override
    public List<Factura> readAllNative() {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM factura",
                Factura.class);

        return query.getResultList();
    }

    // Read by number con Named Query
    @Override
    public Optional<Factura> readByNumberNamed(String numero) {
        TypedQuery<Factura> miQuery = this.entityManager.createNamedQuery(
                "Factura.BuscarPorNumero", Factura.class);

        miQuery.setParameter("numero", numero);

        Factura factura = null;

        if (!miQuery.getResultList().isEmpty()) {
            factura = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(factura);
    }

    // Read all con Named Query
    @Override
    public List<Factura> readAllNamed() {
        TypedQuery<Factura> miQuery = this.entityManager.createNamedQuery(
                "Factura.BuscarTodos", Factura.class);

        return miQuery.getResultList();
    }

    // Read by number con named native query
    @Override
    public Optional<Factura> readByNumberNamedNative(String numero) {
        TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery(
                "Factura.BuscarPorNumeroNamedNative", Factura.class);

        myQuery.setParameter("numero", numero);

        Factura factura = null;
        if (!myQuery.getResultList().isEmpty()) {
            factura = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(factura);
    }

    // Read all con named native query
    @Override
    public List<Factura> readAllNamedNative() {
        TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery(
                "Factura.BuscarTodosNamedNative", Factura.class);

        return myQuery.getResultList();
    }
}