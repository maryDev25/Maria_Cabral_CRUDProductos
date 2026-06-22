package com.programacion.CRUD_productos.repositorio;

import com.programacion.CRUD_productos.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}