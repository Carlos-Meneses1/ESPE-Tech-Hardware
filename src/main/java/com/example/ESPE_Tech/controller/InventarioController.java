package com.example.ESPE_Tech.controller;

import com.example.ESPE_Tech.dto.CategoriaReporteDTO;
import com.example.ESPE_Tech.service.AiService;
import com.example.ESPE_Tech.service.InventarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService inventarioService;
    private final AiService aiService;

    public InventarioController(InventarioService inventarioService, AiService aiService) {
        this.inventarioService = inventarioService;
        this.aiService = aiService;
    }

    @GetMapping("/reporte-imperativo")
    public List<CategoriaReporteDTO> reporteImperativo() {
        return inventarioService.procesarImperativo();
    }

    @GetMapping("/reporte-funcional")
    public List<CategoriaReporteDTO> reporteFuncional() {
        return inventarioService.procesarFuncional();
    }

    @GetMapping("/resumen-ai")
    public String resumenAi() {
        List<CategoriaReporteDTO> reporte = inventarioService.procesarFuncional();
        return aiService.generarResumenInventario(reporte);
    }
}