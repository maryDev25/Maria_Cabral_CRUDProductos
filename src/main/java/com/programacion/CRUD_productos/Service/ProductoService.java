package com.programacion.CRUD_productos.Service;


import com.programacion.CRUD_productos.model.Producto;
import com.programacion.CRUD_productos.repositorio.CategoriaRepository;
import com.programacion.CRUD_productos.repositorio.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;

    public List<Producto> filtrar(String nombre, Long catId,
                                  BigDecimal precMin, BigDecimal precMax,
                                  LocalDate desde, LocalDate hasta) {
        return productoRepo.filtrar(
                (nombre != null && nombre.isBlank() ? null : nombre),
                catId,
                precMin,
                precMax,
                desde  != null ? desde.atStartOfDay() : null,
                hasta  != null ? hasta.atTime(23, 59, 59) : null
        );
    }

    @Transactional
    public void guardar(Producto p, List<Long> catIds) {
        var cats = catIds.stream()
                .map(id -> categoriaRepo.findById(id).orElseThrow())
                .collect(Collectors.toSet());
        p.setCategorias(cats);
        if (p.getFechaCarga() == null) p.setFechaCarga(LocalDateTime.now());
        productoRepo.save(p);
    }

    public Producto buscarPorId(Long id) {
        return productoRepo.findById(id).orElseThrow();
    }

    @Transactional
    public void eliminar(Long id) { productoRepo.deleteById(id); }
}
