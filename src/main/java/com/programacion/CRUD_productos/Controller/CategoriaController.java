package com.programacion.CRUD_productos.Controller;


import com.programacion.CRUD_productos.model.Categoria;
import com.programacion.CRUD_productos.Service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", service.listar());
        model.addAttribute("categoria", new Categoria());
        return "categorias";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute Categoria categoria,
                          BindingResult result,
                          RedirectAttributes ra,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categorias", service.listar());
            model.addAttribute("error", "Corrige los errores.");
            return "categorias";
        }
        service.guardar(categoria);
        ra.addFlashAttribute("exito", "Categoría guardada correctamente.");
        return "redirect:/categorias";
    }
}