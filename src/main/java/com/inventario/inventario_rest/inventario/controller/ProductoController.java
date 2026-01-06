package com.inventario.inventario_rest.inventario.controller;

import com.inventario.inventario_rest.inventario.entity.Producto;
import com.inventario.inventario_rest.inventario.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/productos")
    public List<Producto> listarProductos() {
        return productoService.listar();
    }

    @GetMapping("/inventario")
    public List<Producto> listarInventario() {
        return listarProductos();
    }

    @PostMapping("/productos")
    public Map<String, Object> crearProducto(@RequestBody Producto producto) {
        Producto guardado = productoService.guardar(producto);
        Map<String, Object> res = new HashMap<>();
        res.put("success", Boolean.TRUE);
        res.put("id", guardado.getId());
        return res;
    }

    @GetMapping("/productos/{id}")
    public ResponseEntity<?> obtenerProducto(@PathVariable Long id) {
        Producto p = productoService.buscarPorId(id);
        if (p == null) {
            return ResponseEntity.status(404).body(Map.of("error", "No se encontro el producto"));
        }
        return ResponseEntity.ok(p);
    }

    @PutMapping("/productos/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Long id, @RequestBody Producto request) {
        Producto p = productoService.buscarPorId(id);
        if (p == null) {
            return ResponseEntity.status(404).body(Map.of("error", "No se encontro el id: " + id));
        }

        p.setPrecioCompra(request.getPrecioCompra());
        p.setPrecioVenta(request.getPrecioVenta());
        p.setCantidad(request.getCantidad());

        productoService.guardar(p);

        return ResponseEntity.ok(Map.of("success", Boolean.TRUE));
    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        Producto p = productoService.buscarPorId(id);
        if (p == null) {
            return ResponseEntity.status(404).body(Map.of("error", "No se encontro el id: " + id));
        }

        productoService.eliminarPorId(id);

        Map<String, Object> res = new HashMap<>();
        res.put("success", Boolean.TRUE);
        res.put("deleted", 1);
        return ResponseEntity.ok(res);
    }
}
