package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Auditoria;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        entityManager.persist(auditoria);
    }
}