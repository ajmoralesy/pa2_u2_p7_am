package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;

public interface EnvioRepository {

    void create(Envio envio);

    Optional<Envio> read(Integer id);

    // Buscar por codigo
    Optional<Envio> readByCodigo(String codigo);

    // Buscar todos
    List<Envio> readAll();

    // Read by codigo con Native Query
    Optional<Envio> readByCodigoNative(String codigo);

    // Read all con Native Query
    List<Envio> readAllNative();

    // Read by codigo con Named Query
    public Optional<Envio> readByCodigoNamed(String codigo);

    // Read all con Named Query
    public List<Envio> readAllNamed();

    // Read by codigo con named native query
    public Optional<Envio> readByCodigoNamedNative(String codigo);

    // Read all con named native query
    public List<Envio> readAllNamedNative();

    void update(Envio envio);

    void delete(Integer id);
}