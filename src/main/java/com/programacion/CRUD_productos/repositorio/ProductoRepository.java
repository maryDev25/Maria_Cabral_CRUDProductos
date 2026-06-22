package com.programacion.CRUD_productos.repositorio;

import com.programacion.CRUD_productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @Query("""
        SELECT DISTINCT p FROM Producto p
        LEFT JOIN FETCH p.categorias c
        WHERE (:nombre   IS NULL OR LOWER(p.nombreProducto) LIKE LOWER(CONCAT('%',:nombre,'%')))
          AND (:catId    IS NULL OR c.id = :catId)
          AND (:precMin  IS NULL OR p.precio >= :precMin)
          AND (:precMax  IS NULL OR p.precio <= :precMax)
          AND (:desde    IS NULL OR p.fechaCarga >= :desde)
          AND (:hasta    IS NULL OR p.fechaCarga <= :hasta)
        ORDER BY p.id DESC
    """)
    List<Producto> filtrar(
            @Param("nombre")  String nombre,
            @Param("catId")   Long catId,
            @Param("precMin") BigDecimal precMin,
            @Param("precMax") BigDecimal precMax,
            @Param("desde")   LocalDateTime desde,
            @Param("hasta")   LocalDateTime hasta
    );
}