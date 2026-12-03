package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.Query;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Cliente read(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Cliente cliente = this.read(id);

        if (cliente != null) {
            this.entityManager.remove(cliente);
        }
    }

    @Override
    public Optional<Cliente> readByName(String nombre) {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
                "SELECT c FROM Cliente c WHERE c.nombre = :nombreVariable",
                Cliente.class);

        query.setParameter("nombreVariable", nombre);
        Cliente cliente = null;
        List<Cliente> resultados = query.getResultList();
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
                "SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    // Read by name con Native Query
    @Override
    public Optional<Cliente> readByNameNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM cliente c WHERE c.cli_nombre = :nombre",
                Cliente.class);

        myQuery.setParameter("nombre", nombre);
        Cliente cliente = (Cliente) myQuery.getSingleResultOrNull();
        return Optional.ofNullable(cliente);
    }

    // Read all con Native Query
    @Override
    public List<Cliente> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM cliente", Cliente.class);

        return (List<Cliente>) myQuery.getResultList();
    }

    // Read by name con Named Query
    @Override
    public Optional<Cliente> readByNameNamed(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.BuscarPorNombre", Cliente.class);

        miQuery.setParameter("nombre", nombre);

        Cliente cliente = null;

        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    // Read all con Named Query
    @Override
    public List<Cliente> readAllNamed() {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.BuscarTodos", Cliente.class);

        return miQuery.getResultList();
    }

    // Read by name con named native query
    @Override
    public Optional<Cliente> readByNameNamedNative(String nombre) {
        TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery(
                "Cliente.BuscarPorNombreNamedNative", Cliente.class);

        myQuery.setParameter("nombre", nombre);

        Cliente cliente = null;
        if (!myQuery.getResultList().isEmpty()) {
            cliente = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    // Read all con named native query
    @Override
    public List<Cliente> readAllNamedNative() {
        TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery(
                "Cliente.BuscarTodosNamedNative", Cliente.class);

        return myQuery.getResultList();
    }
}