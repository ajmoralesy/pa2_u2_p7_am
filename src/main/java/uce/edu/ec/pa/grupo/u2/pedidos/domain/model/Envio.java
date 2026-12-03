package uce.edu.ec.pa.grupo.u2.pedidos.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

@NamedQueries({
        @NamedQuery(name = "Envio.BuscarPorCodigo", query = "SELECT e FROM Envio e WHERE e.codigo = :codigo"),
        @NamedQuery(name = "Envio.BuscarTodos", query = "SELECT e FROM Envio e")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Envio.BuscarPorCodigoNamedNative", query = "SELECT * FROM envio e WHERE e.env_codigo = :codigo", resultClass = Envio.class),
        @NamedNativeQuery(name = "Envio.BuscarTodosNamedNative", query = "SELECT * FROM envio", resultClass = Envio.class)
})
@Entity
@Table(name = "envio")
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_envio")
    @SequenceGenerator(name = "seq_envio", sequenceName = "seq_envio", allocationSize = 1)
    @Column(name = "env_id")
    private Integer id;

    @Column(name = "env_codigo")
    private String codigo;

    @Column(name = "env_direccion")
    private String direccion;

    @Column(name = "env_fecha_envio")
    private LocalDate fechaEnvio;

    @Column(name = "env_costo")
    private BigDecimal costo;

    @Column(name = "env_estado")
    private String estado;

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDate fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "\n========== ENVIO ==========" +
                "\nID        : " + id +
                "\nCodigo    : " + codigo +
                "\nDireccion : " + direccion +
                "\nFecha     : " + fechaEnvio +
                "\nCosto     : $" + costo +
                "\nEstado    : " + estado +
                "\n===========================";
    }
}
