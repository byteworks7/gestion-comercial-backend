package com.example.gestion.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.DashboardResponse;
import com.example.gestion.dto.ProductoMasVendidoResponse;
import com.example.gestion.dto.StockBajoResponse;
import com.example.gestion.entity.Inventario;
import com.example.gestion.entity.Producto;
import com.example.gestion.repository.ClienteRepository;
import com.example.gestion.repository.DetalleVentaRepository;
import com.example.gestion.repository.InventarioRepository;
import com.example.gestion.repository.ProductoRepository;
import com.example.gestion.repository.ProveedorRepository;
import com.example.gestion.repository.VentaRepository;

@Service
public class ReporteService {

    private final InventarioRepository inventarioRepository;
    private final ProductoRepository productoRepository;
    private final DetalleVentaRepository detalleVentaRepository;
    private final ClienteRepository clienteRepository;
    private final ProveedorRepository proveedorRepository;
    private final VentaRepository ventaRepository;

    public ReporteService(InventarioRepository inventarioRepository,
                          ProductoRepository productoRepository,
                          DetalleVentaRepository detalleVentaRepository,
                          ClienteRepository clienteRepository,
                          ProveedorRepository proveedorRepository,
                          VentaRepository ventaRepository) {
        this.inventarioRepository = inventarioRepository;
        this.productoRepository = productoRepository;
        this.detalleVentaRepository = detalleVentaRepository;
        this.clienteRepository = clienteRepository;
        this.proveedorRepository = proveedorRepository;
        this.ventaRepository = ventaRepository;
    }

    public List<StockBajoResponse> obtenerStockBajo() {
        List<Inventario> inventarios = inventarioRepository.findAll();
        List<StockBajoResponse> resultado = new ArrayList<>();

        for (Inventario inv : inventarios) {
            Producto producto = productoRepository.findById(inv.getIdProducto()).orElse(null);

            if (producto != null) {
                int disponible = inv.getStockActual() - inv.getStockReservado();

                if (disponible <= producto.getStockMinimo()) {
                    StockBajoResponse r = new StockBajoResponse();
                    r.setIdSucursal(inv.getIdSucursal());
                    r.setIdProducto(inv.getIdProducto());
                    r.setStockActual(inv.getStockActual());
                    r.setStockReservado(inv.getStockReservado());
                    r.setStockDisponible(disponible);
                    r.setStockMinimo(producto.getStockMinimo());
                    resultado.add(r);
                }
            }
        }

        return resultado;
    }

    public List<ProductoMasVendidoResponse> obtenerProductosMasVendidos() {
        List<Object[]> datos = detalleVentaRepository.obtenerProductosMasVendidos();
        List<ProductoMasVendidoResponse> resultado = new ArrayList<>();

        for (Object[] fila : datos) {
            ProductoMasVendidoResponse r = new ProductoMasVendidoResponse();
            r.setIdProducto((Integer) fila[0]);
            r.setCantidadVendida(((Number) fila[1]).intValue());
            r.setMontoVendido((BigDecimal) fila[2]);
            resultado.add(r);
        }

        return resultado;
    }

    public DashboardResponse obtenerDashboard() {
        DashboardResponse d = new DashboardResponse();
        d.setTotalProductos((long) productoRepository.findAll().size());
        d.setTotalClientes((long) clienteRepository.findAll().size());
        d.setTotalProveedores((long) proveedorRepository.findAll().size());
        d.setTotalVentas((long) ventaRepository.findAll().size());
        d.setMontoTotalVentas(ventaRepository.sumarTotalVentas());
        return d;
    }
}