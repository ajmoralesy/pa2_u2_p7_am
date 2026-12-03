package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    public Cliente buscarPorId(Integer id) {
        return this.clienteRepository.read(id);
    }

    // Read by name
    public Optional<Cliente> readByName(String nombre) {
        return this.clienteRepository.readByName(nombre);
    }

    // Read all
    public List<Cliente> readAll() {
        return this.clienteRepository.readAll();
    }

    // Read by name con Native Query
    public Optional<Cliente> readByNameNative(String nombre) {
        return this.clienteRepository.readByNameNative(nombre);
    }

    // Read all con Native Query
    public List<Cliente> readAllNative() {
        return this.clienteRepository.readAllNative();
    }

    // Read by name con Named Query
    public Optional<Cliente> readByNameNamed(String nombre) {
        return this.clienteRepository.readByNameNamed(nombre);
    }

    // Read all con Named Query
    public List<Cliente> readAllNamed() {
        return this.clienteRepository.readAllNamed();
    }

    // Read by name con named native query
    public Optional<Cliente> readByNameNamedNative(String nombre) {
        return this.clienteRepository.readByNameNamedNative(nombre);
    }

    // Read all con named native query
    public List<Cliente> readAllNamedNative() {
        return this.clienteRepository.readAllNamedNative();
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.delete(id);
    }
}