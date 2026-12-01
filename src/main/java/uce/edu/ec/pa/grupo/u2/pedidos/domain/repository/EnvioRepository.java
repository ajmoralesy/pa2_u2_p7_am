package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Envio;

public interface EnvioRepository {

    void create(Envio envio);

    Optional<Envio> read(Integer id);

    void update(Envio envio);

    void delete(Integer id);

} 