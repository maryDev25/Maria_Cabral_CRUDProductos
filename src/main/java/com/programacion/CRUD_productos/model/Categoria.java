package com.programacion.CRUD_productos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.Set;

@Entity
@Table(name = "categorias")
@Data @NoArgsConstructor @AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Column(name = "nombre_categoria", nullable = false)
    private String nombreCategoria;

    // AÑADIDO: Excluir de equals, hashCode y toString para romper el bucle infinito
    @ManyToMany(mappedBy = "categorias")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Producto> productos;
}