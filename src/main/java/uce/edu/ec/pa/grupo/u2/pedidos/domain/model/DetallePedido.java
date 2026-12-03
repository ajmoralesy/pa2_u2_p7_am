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
        @NamedQuery(name = "DetallePedido.BuscarPorDescripcion", query = "SELECT d FROM DetallePedido d WHERE d.descripcion = :descripcion"),
        @NamedQuery(name = "DetallePedido.BuscarTodos", query = "SELECT d FROM DetallePedido d")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "DetallePedido.BuscarPorDescripcionNamedNative", query = "SELECT * FROM detalle_pedido d WHERE d.det_descripcion = :descripcion", resultClass = DetallePedido.class),
        @NamedNativeQuery(name = "DetallePedido.BuscarTodosNamedNative", query = "SELECT * FROM detalle_pedido", resultClass = DetallePedido.class)
})
@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @Id
    @SequenceGenerator(name = "detalle_pedido_seq", sequenceName = "detalle_pedido_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "detalle_pedido_seq")
    @Column(name = "det_id")
    private Integer id;

    @Column(name = "det_cantidad")
    private Integer cantidad;

    @Column(name = "det_precio_unitario")
    private Double precioUnitario;

    @Column(name = "det_subtotal")
    private Double subtotal;

    @Column(name = "det_descripcion")
    private String descripcion;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return String.format("""
                ====================================
                      DETALLE DEL PEDIDO
                ====================================
                ID              : %s
                Cantidad        : %s
                Precio unitario : $%s
                Subtotal        : $%s
                Descripción     : %s
                ====================================
                """, id, cantidad, precioUnitario, subtotal, descripcion);
    }
}
