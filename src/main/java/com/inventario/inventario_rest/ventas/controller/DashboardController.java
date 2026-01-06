package com.inventario.inventario_rest.ventas.controller;

import com.inventario.inventario_rest.ventas.repository.DashboardRepository;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DashboardRepository dashboardRepository;

    public DashboardController(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }

    @GetMapping("/dashboard-subcategorias")
    public List<Map<String, Object>> dashboardSubcategorias() {
        List<DashboardRepository.DashboardSubcategoriaRow> rows = dashboardRepository.dashboardSubcategorias();
        List<Map<String, Object>> res = new ArrayList<>();

        for (DashboardRepository.DashboardSubcategoriaRow r : rows) {
            Map<String, Object> m = new HashMap<>();
            m.put("producto", r.getProducto());
            m.put("anio", r.getAnio());
            m.put("mes", nombreMes(r.getMesNumero()));
            m.put("ventas", r.getVentas());

            BigDecimal precio = r.getPrecio() != null ? r.getPrecio() : BigDecimal.ZERO;
            m.put("precio", precio);
            m.put("ingresos", precio.multiply(BigDecimal.valueOf(r.getVentas() != null ? r.getVentas() : 0L)));

            res.add(m);
        }

        return res;
    }

    private String nombreMes(Integer mesNumero) {
        if (mesNumero == null) return "";
        return switch (mesNumero) {
            case 1 -> "Enero";
            case 2 -> "Febrero";
            case 3 -> "Marzo";
            case 4 -> "Abril";
            case 5 -> "Mayo";
            case 6 -> "Junio";
            case 7 -> "Julio";
            case 8 -> "Agosto";
            case 9 -> "Septiembre";
            case 10 -> "Octubre";
            case 11 -> "Noviembre";
            case 12 -> "Diciembre";
            default -> String.valueOf(mesNumero);
        };
    }
}
