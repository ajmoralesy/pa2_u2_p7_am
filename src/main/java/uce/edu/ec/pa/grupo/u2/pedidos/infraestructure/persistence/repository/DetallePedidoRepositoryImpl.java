package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;

@ApplicationScoped
public class DetallePedidoRepositoryImpl implements DetallePedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(DetallePedido detallePedido) {
        this.entityManager.persist(detallePedido);
    }

    @Override
    public DetallePedido read(Integer id) {
        return this.entityManager.find(DetallePedido.class, id);
    }

    @Override
    public void update(DetallePedido detallePedido) {
        this.entityManager.merge(detallePedido);
    }

    @Override
    public void delete(Integer id) {
        DetallePedido detallePedido = this.read(id);

        if (detallePedido != null) {
            this.entityManager.remove(detallePedido);
        }
    }

    @Override
    public Optional<DetallePedido> readByDescription(String descripcion) {

        TypedQuery<DetallePedido> query = this.entityManager.createQuery(
                "SELECT d FROM DetallePedido d WHERE d.descripcion = :descripcionVariable",
                DetallePedido.class);

        query.setParameter("descripcionVariable", descripcion);

        DetallePedido detallePedido = null;

        List<DetallePedido> resultados = query.getResultList();

        if (!resultados.isEmpty()) {
            detallePedido = resultados.get(0);
        }

        return Optional.ofNullable(detallePedido);
    }

    @Override
    public List<DetallePedido> readAll() {

        TypedQuery<DetallePedido> query = this.entityManager.createQuery(
                "SELECT d FROM DetallePedido d", DetallePedido.class);

        return query.getResultList();
    }

    // Read by description con Native Query
    @Override
    public Optional<DetallePedido> readByDescriptionNative(String descripcion) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalle_pedido d WHERE d.det_descripcion = :descripcion",
                DetallePedido.class);

        myQuery.setParameter("descripcion", descripcion);
        DetallePedido detallePedido = (DetallePedido) myQuery.getSingleResultOrNull();
        return Optional.ofNullable(detallePedido);
    }

    // Read all con Native Query
    @Override
    public List<DetallePedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalle_pedido", DetallePedido.class);

        return (List<DetallePedido>) myQuery.getResultList();
    }

    // Read by description con Named Query
    @Override
    public Optional<DetallePedido> readByDescriptionNamed(String descripcion) {
        TypedQuery<DetallePedido> miQuery = this.entityManager.createNamedQuery(
                "DetallePedido.BuscarPorDescripcion", DetallePedido.class);

        miQuery.setParameter("descripcion", descripcion);

        DetallePedido detallePedido = null;

        if (!miQuery.getResultList().isEmpty()) {
            detallePedido = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(detallePedido);
    }

    // Read all con Named Query
    @Override
    public List<DetallePedido> readAllNamed() {
        TypedQuery<DetallePedido> miQuery = this.entityManager.createNamedQuery(
                "DetallePedido.BuscarTodos", DetallePedido.class);

        return miQuery.getResultList();
    }

    // Read by description con named native query
    @Override
    public Optional<DetallePedido> readByDescriptionNamedNative(String descripcion) {
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery(
                "DetallePedido.BuscarPorDescripcionNamedNative", DetallePedido.class);

        myQuery.setParameter("descripcion", descripcion);

        DetallePedido detallePedido = null;
        if (!myQuery.getResultList().isEmpty()) {
            detallePedido = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(detallePedido);
    }

    // Read all con named native query
    @Override
    public List<DetallePedido> readAllNamedNative() {
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery(
                "DetallePedido.BuscarTodosNamedNative", DetallePedido.class);

        return myQuery.getResultList();
    }

}