package com.example.ESPE_Tech.dto;

import java.math.BigDecimal;

public class CategoriaReporteDTO {

    private String categoria;
    private long totalEquipos;
    private BigDecimal valorTotal;
    private BigDecimal promedioPrecio;
    private String equipoMasCaro;

    public CategoriaReporteDTO(String categoria, long totalEquipos, BigDecimal valorTotal, BigDecimal promedioPrecio, String equipoMasCaro) {
        this.categoria = categoria;
        this.totalEquipos = totalEquipos;
        this.valorTotal = valorTotal;
        this.promedioPrecio = promedioPrecio;
        this.equipoMasCaro = equipoMasCaro;
    }

    public String getCategoria() { return categoria; }
    public long getTotalEquipos() { return totalEquipos; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public BigDecimal getPromedioPrecio() { return promedioPrecio; }
    public String getEquipoMasCaro() { return equipoMasCaro; }
}