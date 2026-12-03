package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.Query;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;

@ApplicationScoped
public class EnvioRepositoryImpl implements EnvioRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Envio envio) {
        this.entityManager.persist(envio);
    }

    @Override
    public Optional<Envio> read(Integer id) {
        Envio envio = this.entityManager.find(Envio.class, id);
        return Optional.ofNullable(envio);
    }

    @Override
    public void update(Envio envio) {
        this.entityManager.merge(envio);
    }

    @Override
    public void delete(Integer id) {
        Optional<Envio> envio = this.read(id);
        envio.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Envio> readByCodigo(String codigo) {
        TypedQuery<Envio> query = this.entityManager.createQuery(
                "SELECT e FROM Envio e WHERE e.codigo = :codigoVariable",
                Envio.class);

        query.setParameter("codigoVariable", codigo);

        return query.getResultList().stream().findFirst();
    }

    @Override
    public List<Envio> readAll() {
        TypedQuery<Envio> query = this.entityManager.createQuery(
                "SELECT e FROM Envio e", Envio.class);

        return query.getResultList();
    }

    // Read by codigo con Native Query
    @Override
    public Optional<Envio> readByCodigoNative(String codigo) {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM envio WHERE env_codigo = :codigoVariable",
                Envio.class);

        query.setParameter("codigoVariable", codigo);

        return query.getResultList().stream().findFirst();
    }

    // Read all con Native Query
    @Override
    public List<Envio> readAllNative() {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM envio",
                Envio.class);

        return query.getResultList();
    }

    // Read by codigo con Named Query
    @Override
    public Optional<Envio> readByCodigoNamed(String codigo) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.BuscarPorCodigo", Envio.class);

        miQuery.setParameter("codigo", codigo);

        Envio envio = null;

        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    // Read all con Named Query
    @Override
    public List<Envio> readAllNamed() {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.BuscarTodos", Envio.class);

        return miQuery.getResultList();
    }

    // Read by codigo con named native query
    @Override
    public Optional<Envio> readByCodigoNamedNative(String codigo) {
        TypedQuery<Envio> myQuery = this.entityManager.createNamedQuery(
                "Envio.BuscarPorCodigoNamedNative", Envio.class);

        myQuery.setParameter("codigo", codigo);

        Envio envio = null;
        if (!myQuery.getResultList().isEmpty()) {
            envio = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    // Read all con named native query
    @Override
    public List<Envio> readAllNamedNative() {
        TypedQuery<Envio> myQuery = this.entityManager.createNamedQuery(
                "Envio.BuscarTodosNamedNative", Envio.class);

        return myQuery.getResultList();
    }

}