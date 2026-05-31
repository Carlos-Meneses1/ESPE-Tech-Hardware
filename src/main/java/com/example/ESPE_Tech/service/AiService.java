package com.example.ESPE_Tech.service;

import com.example.ESPE_Tech.dto.CategoriaReporteDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class AiService {

    public String generarResumenInventario(List<CategoriaReporteDTO> reporte) {

        long totalEquipos = reporte.stream()
                .mapToLong(CategoriaReporteDTO::getTotalEquipos)
                .sum();

        BigDecimal valorTotalGeneral = reporte.stream()
                .map(CategoriaReporteDTO::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        CategoriaReporteDTO categoriaMayorValor = reporte.stream()
                .max(Comparator.comparing(CategoriaReporteDTO::getValorTotal))
                .orElse(null);

        if (categoriaMayorValor == null) {
            return "No existen datos suficientes para generar el resumen del inventario.";
        }

        return "Resumen de Inventario: se analizaron " + totalEquipos +
                " equipos activos comprados en los últimos 5 años. " +
                "El valor total acumulado del inventario es de $" + valorTotalGeneral +
                ". La categoría con mayor valor acumulado es " +
                categoriaMayorValor.getCategoria() +
                ", con un valor total de $" + categoriaMayorValor.getValorTotal() +
                ". El equipo más caro registrado en esa categoría es " +
                categoriaMayorValor.getEquipoMasCaro() + ".";
    }
}