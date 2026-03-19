package com.example.gestion.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion.dto.DashboardResponse;
import com.example.gestion.dto.ProductoMasVendidoResponse;
import com.example.gestion.dto.StockBajoResponse;
import com.example.gestion.service.ReporteService;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/stock-bajo")
    public List<StockBajoResponse> stockBajo() {
        return reporteService.obtenerStockBajo();
    }

    @GetMapping("/productos-mas-vendidos")
    public List<ProductoMasVendidoResponse> productosMasVendidos() {
        return reporteService.obtenerProductosMasVendidos();
    }

    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {
        return reporteService.obtenerDashboard();
    }
}