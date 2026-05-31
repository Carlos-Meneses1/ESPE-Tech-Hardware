package com.example.ESPE_Tech.service;

import com.example.ESPE_Tech.persistence.HardwareEntity;
import com.example.ESPE_Tech.persistence.HardwareRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class DataGeneratorService implements CommandLineRunner {

    private final HardwareRepository repository;

    public DataGeneratorService(HardwareRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;

        String[] categorias = {"Laptop", "PC", "Servidor"};
        String[] estados = {"ACTIVO", "DEBAJA"};
        String[] modelos = {"Dell XPS", "HP EliteBook", "Lenovo ThinkPad", "Apple MacBook", "Asus ZenBook", "Acer Aspire", "MSI Titan", "Toshiba Dynabook"};
        Random random = new Random();

        List<HardwareEntity> lista = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            String modelo = modelos[random.nextInt(modelos.length)];
            String categoria = categorias[random.nextInt(categorias.length)];
            BigDecimal precio = BigDecimal.valueOf(200 + random.nextInt(4800));
            LocalDate fecha = LocalDate.now().minusDays(random.nextInt(3650));
            String estado = estados[random.nextInt(estados.length)];
            lista.add(new HardwareEntity(modelo, categoria, precio, fecha, estado));
        }
        repository.saveAll(lista);
        System.out.println("✅ 10,000 registros generados correctamente.");
    }
}