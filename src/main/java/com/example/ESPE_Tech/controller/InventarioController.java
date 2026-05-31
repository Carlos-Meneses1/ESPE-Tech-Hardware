package com.example.ESPE_Tech.controller;

import com.example.ESPE_Tech.dto.CategoriaReporteDTO;
import com.example.ESPE_Tech.service.InventarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping("/reporte-imperativo")
    public List<CategoriaReporteDTO> reporteImperativo() {
        return inventarioService.procesarImperativo();
    }

    @GetMapping("/reporte-funcional")
    public List<CategoriaReporteDTO> reporteFuncional() {
        return inventarioService.procesarFuncional();
    }
}