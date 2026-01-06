package com.inventario.inventario_rest.ventas.repository;

import com.inventario.inventario_rest.inventario.entity.Producto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface DashboardRepository extends Repository<Producto, Long> {

    interface DashboardSubcategoriaRow {
        String getProducto();
        Integer getAnio();
        Integer getMesNumero();
        Long getVentas();
        BigDecimal getPrecio();
    }

    @Query(value = """
        SELECT
          COALESCE(prod.subcategoria, 'Sin subcategoria') AS producto,
          EXTRACT(YEAR  FROM v.fecha)                     AS anio,
          EXTRACT(MONTH FROM v.fecha)                     AS mesNumero,
          SUM(vd.cantidad)                                AS ventas,
          AVG(vd.precio)                                  AS precio
        FROM ventas_detalles vd
        JOIN ventas v       ON v.id = vd.ventaid
        JOIN productos prod ON prod.id = vd.productoid
        GROUP BY
          COALESCE(prod.subcategoria, 'Sin subcategoria'),
          EXTRACT(YEAR  FROM v.fecha),
          EXTRACT(MONTH FROM v.fecha)
        ORDER BY anio, mesNumero, producto
        """, nativeQuery = true)
    List<DashboardSubcategoriaRow> dashboardSubcategorias();
}
