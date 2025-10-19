package com.marketapp.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_venta")
public class DetailSale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "venta_id")
    private Sale venta;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Product producto;

    private int cantidad;
    private double subtotal;

    public Long getId() {
        return id;
    }
    public Sale getVenta() {
        return venta;
    }
    public void setVenta(Sale venta) {
        this.venta = venta;
    }
    public Product getProducto() {
        return producto;
    }
    public void setProducto(Product producto) {
        this.producto = producto;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public double getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}
