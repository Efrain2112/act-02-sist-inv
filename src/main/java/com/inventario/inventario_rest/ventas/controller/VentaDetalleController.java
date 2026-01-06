package com.inventario.inventario_rest.ventas.controller;

import com.inventario.inventario_rest.ventas.repository.VentaDetalleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class VentaDetalleController {

    private final VentaDetalleRepository ventaDetalleRepository;

    public VentaDetalleController(VentaDetalleRepository ventaDetalleRepository) {
        this.ventaDetalleRepository = ventaDetalleRepository;
    }

    @GetMapping("/ventas-detalle/{ventaId}")
    public ResponseEntity<List<VentaDetalleRepository.VentaDetalleLinea>> listarDetalle(@PathVariable Long ventaId) {
        return ResponseEntity.ok(ventaDetalleRepository.findDetalleByVentaId(ventaId));
    }
}
