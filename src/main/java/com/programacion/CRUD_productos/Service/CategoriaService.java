package com.programacion.CRUD_productos.Service;


import com.programacion.CRUD_productos.model.Categoria;
import com.programacion.CRUD_productos.repositorio.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository repo;

    public List<Categoria> listar() { return repo.findAll(); }

    @Transactional
    public void guardar(Categoria c) { repo.save(c); }

    public Categoria buscarPorId(Long id) {
        return repo.findById(id).orElseThrow();
    }
}