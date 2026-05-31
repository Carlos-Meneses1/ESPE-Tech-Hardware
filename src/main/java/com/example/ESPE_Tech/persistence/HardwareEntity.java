package com.example.ESPE_Tech.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "hardware")
public class HardwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String modelo;

    @Column(nullable = false)
    private String categoria;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal precio;

    @Column(nullable = false)
    private LocalDate fechaCompra;

    @Column(nullable = false)
    private String estado;

    public HardwareEntity() {}

    public HardwareEntity(String modelo, String categoria, BigDecimal precio, LocalDate fechaCompra, String estado) {
        this.modelo = modelo;
        this.categoria = categoria;
        this.precio = precio;
        this.fechaCompra = fechaCompra;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public String getModelo() { return modelo; }
    public String getCategoria() { return categoria; }
    public BigDecimal getPrecio() { return precio; }
    public LocalDate getFechaCompra() { return fechaCompra; }
    public String getEstado() { return estado; }
}