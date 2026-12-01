package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;

import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    // Create
    public void create(Cliente cliente);

    // Read
    public Cliente read(Integer id);

    // Read by name
    public Optional<Cliente> readByName(String nombre);

    // Read all
    public List<Cliente> readAll();

    // Read by name con Native Query
    public Optional<Cliente> readByNameNative(String nombre);

    // Read all con Native Query
    public List<Cliente> readAllNative();

    // Update
    public void update(Cliente cliente);

    // Delete
    public void delete(Integer id);
}