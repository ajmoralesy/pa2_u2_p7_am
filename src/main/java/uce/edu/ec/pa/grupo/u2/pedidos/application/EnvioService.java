package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;

@ApplicationScoped
@Transactional
public class EnvioService {

    @Inject
    private EnvioRepository envioRepository;

    public void guardar(Envio envio) {
        this.envioRepository.create(envio);
    }

    public Optional<Envio> buscarPorId(Integer id) {
        return this.envioRepository.read(id);
    }

    public List<Envio> buscarTodos() {
        return this.envioRepository.readAll();
    }

    public Optional<Envio> buscarPorCodigo(String codigo) {
        return this.envioRepository.readByCodigo(codigo);
    }

    // Read by codigo con Native Query
    public Optional<Envio> readByCodigoNative(String codigo) {
        return this.envioRepository.readByCodigoNative(codigo);
    }

    // Read all con Native Query
    public List<Envio> readAllNative() {
        return this.envioRepository.readAllNative();
    }

    // Read by codigo con Named Query
    public Optional<Envio> readByCodigoNamed(String codigo) {
        return this.envioRepository.readByCodigoNamed(codigo);
    }

    // Read all con Named Query
    public List<Envio> readAllNamed() {
        return this.envioRepository.readAllNamed();
    }

    // Read by codigo con named native query
    public Optional<Envio> readByCodigoNamedNative(String codigo) {
        return this.envioRepository.readByCodigoNamedNative(codigo);
    }

    // Read all con named native query
    public List<Envio> readAllNamedNative() {
        return this.envioRepository.readAllNamedNative();
    }

    public void actualizar(Envio envio) {
        this.envioRepository.update(envio);
    }

    public void eliminar(Integer id) {
        this.envioRepository.delete(id);
    }
}