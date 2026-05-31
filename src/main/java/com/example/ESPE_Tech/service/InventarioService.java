package com.example.ESPE_Tech.service;

import com.example.ESPE_Tech.dto.CategoriaReporteDTO;
import com.example.ESPE_Tech.persistence.HardwareEntity;
import com.example.ESPE_Tech.persistence.HardwareRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

@Service
public class InventarioService {

    private final HardwareRepository repository;

    public InventarioService(HardwareRepository repository) {
        this.repository = repository;
    }

    // ===================== PARADIGMA IMPERATIVO =====================
    public List<CategoriaReporteDTO> procesarImperativo() {
        List<HardwareEntity> todos = repository.findAll();
        LocalDate hacecincoAnios = LocalDate.now().minusYears(5);

        Map<String, List<HardwareEntity>> agrupados = new HashMap<>();
        for (HardwareEntity h : todos) {
            if (h.getEstado().equals("ACTIVO") && h.getFechaCompra().isAfter(hacecincoAnios)) {
                String cat = h.getCategoria();
                if (!agrupados.containsKey(cat)) {
                    agrupados.put(cat, new ArrayList<>());
                }
                agrupados.get(cat).add(h);
            }
        }

        List<CategoriaReporteDTO> resultado = new ArrayList<>();
        for (Map.Entry<String, List<HardwareEntity>> entry : agrupados.entrySet()) {
            String categoria = entry.getKey();
            List<HardwareEntity> equipos = entry.getValue();
            BigDecimal total = BigDecimal.ZERO;
            HardwareEntity masCaro = equipos.get(0);
            for (HardwareEntity e : equipos) {
                total = total.add(e.getPrecio());
                if (e.getPrecio().compareTo(masCaro.getPrecio()) > 0) {
                    masCaro = e;
                }
            }
            BigDecimal promedio = total.divide(BigDecimal.valueOf(equipos.size()), 2, RoundingMode.HALF_UP);
            resultado.add(new CategoriaReporteDTO(categoria, equipos.size(), total, promedio, masCaro.getModelo()));
        }
        return resultado;
    }

    // ===================== PARADIGMA FUNCIONAL =====================
    public List<CategoriaReporteDTO> procesarFuncional() {
        LocalDate hacecincoAnios = LocalDate.now().minusYears(5);

        return repository.findAll().stream()
                .filter(h -> h.getEstado().equals("ACTIVO") && h.getFechaCompra().isAfter(hacecincoAnios))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria))
                .entrySet().stream()
                .map(entry -> {
                    String categoria = entry.getKey();
                    List<HardwareEntity> equipos = entry.getValue();
                    BigDecimal total = equipos.stream()
                            .map(HardwareEntity::getPrecio)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal promedio = total.divide(BigDecimal.valueOf(equipos.size()), 2, RoundingMode.HALF_UP);
                    String masCaro = equipos.stream()
                            .max(Comparator.comparing(HardwareEntity::getPrecio))
                            .map(HardwareEntity::getModelo)
                            .orElse("N/A");
                    return new CategoriaReporteDTO(categoria, equipos.size(), total, promedio, masCaro);
                })
                .collect(Collectors.toList());
    }
}