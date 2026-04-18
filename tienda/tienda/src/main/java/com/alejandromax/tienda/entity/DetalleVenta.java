package com.alejandromax.tienda.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "detalleventa")
@Data
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_detalle_venta")
    private Integer codigoDetalleVenta;

    private Integer cantidad;

    @Column(name = "precio_unitario")
    private Double precioUnitario;

    private Double subtotal;

    @ManyToOne
    @JoinColumn(name = "productos_codigo_producto")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "ventas_codigo_venta")
    private Venta venta;
}