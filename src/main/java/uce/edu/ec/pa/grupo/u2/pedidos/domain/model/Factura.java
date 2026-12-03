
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
        @NamedQuery(name = "Factura.BuscarPorNumero", query = "SELECT f FROM Factura f WHERE f.numeroFactura = :numero"),
        @NamedQuery(name = "Factura.BuscarTodos", query = "SELECT f FROM Factura f")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Factura.BuscarPorNumeroNamedNative", query = "SELECT * FROM factura f WHERE f.fac_numero_factura = :numero", resultClass = Factura.class),
        @NamedNativeQuery(name = "Factura.BuscarTodosNamedNative", query = "SELECT * FROM factura", resultClass = Factura.class)
})
@Entity
@Table(name = "factura")
public class Factura {

    @Id
    @SequenceGenerator(name = "factura_seq", sequenceName = "factura_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "factura_seq")
    @Column(name = "fac_id")
    private Integer id;

    @Column(name = "fac_numero_factura")
    private String numeroFactura;

    @Column(name = "fac_fecha_emision")
    private String fechaEmision;

    @Column(name = "fac_total")
    private Double total;

    @Column(name = "fac_estado")
    private String estado;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format("""
                ====================================
                      DATOS DE LA FACTURA
                ====================================
                ID              : %s
                Número factura  : %s
                Fecha emisión   : %s
                Total           : $%s
                Estado          : %s
                ====================================
                """, id, numeroFactura, fechaEmision, total, estado);
    }

}
