package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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

}