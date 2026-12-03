package uce.edu.ec.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedNativeQueries;

@NamedQueries({
        @NamedQuery(name = "Cliente.BuscarPorNombre", query = "SELECT c FROM Cliente c WHERE c.nombre = :nombre"),
        @NamedQuery(name = "Cliente.BuscarTodos", query = "SELECT c FROM Cliente c")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Cliente.BuscarPorNombreNamedNative", query = "SELECT * FROM cliente c WHERE c.cli_nombre = :nombre", resultClass = Cliente.class),
        @NamedNativeQuery(name = "Cliente.BuscarTodosNamedNative", query = "SELECT * FROM cliente", resultClass = Cliente.class)
})

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @SequenceGenerator(name = "cliente_seq", sequenceName = "cliente_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq")
    @Column(name = "cli_id")
    private Integer id;

    @Column(name = "cli_nombre")
    private String nombre;

    @Column(name = "cli_apellido")
    private String apellido;

    @Column(name = "cli_correo")
    private String correo;

    @Column(name = "cli_telefono")
    private String telefono;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return String.format("""
                ====================================
                       DATOS DEL CLIENTE
                ====================================
                ID              : %s
                Nombre          : %s
                Apellido        : %s
                Correo          : %s
                Teléfono        : %s
                ====================================
                """, id, nombre, apellido, correo, telefono);
    }
}
