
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
        @NamedQuery(name = "Venta.BuscarPorFecha", query = "SELECT v FROM Venta v WHERE v.fecha = :fecha"),
        @NamedQuery(name = "Venta.BuscarTodos", query = "SELECT v FROM Venta v")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Venta.BuscarPorFechaNamedNative", query = "SELECT * FROM venta v WHERE v.ven_fecha = :fecha", resultClass = Venta.class),
        @NamedNativeQuery(name = "Venta.BuscarTodosNamedNative", query = "SELECT * FROM venta", resultClass = Venta.class)
})
@Entity
@Table(name = "venta")
public class Venta {

    @Id
    @SequenceGenerator(name = "venta_seq", sequenceName = "venta_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "venta_seq")
    @Column(name = "ven_id")
    private Integer id;

    @Column(name = "ven_fecha")
    private String fecha;

    @Column(name = "ven_total")
    private Double total;

    @Column(name = "ven_metodo_pago")
    private String metodoPago;

    @Column(name = "ven_estado")
    private String estado;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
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
                       DATOS DE LA VENTA
                ====================================
                ID              : %s
                Fecha           : %s
                Total           : $%s
                Método de pago  : %s
                Estado          : %s
                ====================================
                """, id, fecha, total, metodoPago, estado);
    }
}
