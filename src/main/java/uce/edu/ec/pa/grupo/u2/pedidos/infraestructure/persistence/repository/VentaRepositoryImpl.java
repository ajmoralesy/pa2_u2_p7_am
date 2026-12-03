package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Venta;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.VentaRepository;

@ApplicationScoped
public class VentaRepositoryImpl implements VentaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Venta venta) {
        this.entityManager.persist(venta);
    }

    @Override
    public Venta read(Integer id) {
        return this.entityManager.find(Venta.class, id);
    }

    @Override
    public void update(Venta venta) {
        this.entityManager.merge(venta);
    }

    @Override
    public void delete(Integer id) {
        Venta venta = this.read(id);

        if (venta != null) {
            this.entityManager.remove(venta);
        }
    }

    @Override
    public Optional<Venta> readByDate(String fecha) {

        TypedQuery<Venta> query = this.entityManager.createQuery(
                "SELECT v FROM Venta v WHERE v.fecha = :fechaVariable",
                Venta.class);

        query.setParameter("fechaVariable", fecha);

        Venta venta = null;

        List<Venta> resultados = query.getResultList();

        if (!resultados.isEmpty()) {
            venta = resultados.get(0);
        }

        return Optional.ofNullable(venta);
    }

    @Override
    public List<Venta> readAll() {

        TypedQuery<Venta> query = this.entityManager.createQuery(
                "SELECT v FROM Venta v", Venta.class);

        return query.getResultList();
    }

    // Read by date con Native Query
    @Override
    public Optional<Venta> readByDateNative(String fecha) {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM venta WHERE ven_fecha = :fechaVariable",
                Venta.class);

        query.setParameter("fechaVariable", fecha);

        return query.getResultList().stream().findFirst();
    }

    // Read all con Native Query
    @Override
    public List<Venta> readAllNative() {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM venta",
                Venta.class);

        return query.getResultList();
    }

    // Read by date con Named Query
    @Override
    public Optional<Venta> readByDateNamed(String fecha) {
        TypedQuery<Venta> miQuery = this.entityManager.createNamedQuery(
                "Venta.BuscarPorFecha", Venta.class);

        miQuery.setParameter("fecha", fecha);

        Venta venta = null;

        if (!miQuery.getResultList().isEmpty()) {
            venta = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(venta);
    }

    // Read all con Named Query
    @Override
    public List<Venta> readAllNamed() {
        TypedQuery<Venta> miQuery = this.entityManager.createNamedQuery(
                "Venta.BuscarTodos", Venta.class);

        return miQuery.getResultList();
    }

    // Read by date con named native query
    @Override
    public Optional<Venta> readByDateNamedNative(String fecha) {
        TypedQuery<Venta> myQuery = this.entityManager.createNamedQuery(
                "Venta.BuscarPorFechaNamedNative", Venta.class);

        myQuery.setParameter("fecha", fecha);

        Venta venta = null;
        if (!myQuery.getResultList().isEmpty()) {
            venta = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(venta);
    }

    // Read all con named native query
    @Override
    public List<Venta> readAllNamedNative() {
        TypedQuery<Venta> myQuery = this.entityManager.createNamedQuery(
                "Venta.BuscarTodosNamedNative", Venta.class);

        return myQuery.getResultList();
    }

}