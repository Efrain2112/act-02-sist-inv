package com.inventario.inventario_rest.ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.inventario_rest.ventas.entity.VentaDetalle;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface VentaDetalleRepository extends JpaRepository<VentaDetalle, Long> {

    interface VentaDetalleLinea {
        Long getDetalleId();
        String getSku();
        String getNombre();
        Integer getCantidad();
        BigDecimal getPrecio();
        BigDecimal getSubtotal();
    }

    @Query(value = """
        SELECT
          vd.id         AS detalleId,
          prod.sku      AS sku,
          prod.nombre   AS nombre,
          vd.cantidad   AS cantidad,
          vd.precio     AS precio,
          vd.subtotal   AS subtotal
        FROM ventas_detalles vd
        JOIN productos prod ON prod.id = vd.productoid
        WHERE vd.ventaid = ?1
        ORDER BY vd.id ASC
        """, nativeQuery = true)
    List<VentaDetalleLinea> findDetalleByVentaId(Long ventaId);
}
