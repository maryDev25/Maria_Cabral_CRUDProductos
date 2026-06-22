package com.programacion.CRUD_productos.Controller;


import com.programacion.CRUD_productos.model.Producto;
import com.programacion.CRUD_productos.Service.CategoriaService;
import com.programacion.CRUD_productos.Service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;


    @GetMapping
    public String listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Long catId,
            @RequestParam(required = false) BigDecimal precMin,
            @RequestParam(required = false) BigDecimal precMax,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            Model model) {

        model.addAttribute("productos",    productoService.filtrar(nombre, catId, precMin, precMax, desde, hasta));
        model.addAttribute("categorias",   categoriaService.listar());
        model.addAttribute("filtroNombre", nombre);
        model.addAttribute("filtroCatId",  catId);
        model.addAttribute("filtroPrecMin",precMin);
        model.addAttribute("filtroPrecMax",precMax);
        model.addAttribute("filtroDesde",  desde);
        model.addAttribute("filtroHasta",  hasta);
        return "productos";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto",   new Producto());
        model.addAttribute("categorias", categoriaService.listar());
        return "form-producto";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Producto p = productoService.buscarPorId(id);
        model.addAttribute("producto",   p);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("catIdsSeleccionados",
                p.getCategorias().stream().map(c -> c.getId()).toList());
        return "form-producto";
    }

    @PostMapping("/guardar")
    public String guardar(
            @Valid @ModelAttribute Producto producto,
            BindingResult result,
            @RequestParam(value = "catIds", required = false) List<Long> catIds,
            RedirectAttributes ra,
            Model model) {

        // ─── Agrega esta línea para rastrear el fallo en la consola de tu IDE ───
        System.out.println("DEBUG - ERRORES DETECTADOS: " + result.getAllErrors());

        if (catIds == null || catIds.isEmpty()) {
            result.rejectValue("categorias", "NotEmpty", "Selecciona al menos una categoría.");
        }

        if (result.hasErrors()) {
            model.addAttribute("categorias", categoriaService.listar());
            model.addAttribute("error", "Corrige los errores del formulario.");
            return "form-producto";
        }

        productoService.guardar(producto, catIds);
        ra.addFlashAttribute("exito", producto.getId() == null ? "Producto creado." : "Producto actualizado.");
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        productoService.eliminar(id);
        ra.addFlashAttribute("exito", "Producto eliminado.");
        return "redirect:/productos";
    }
}
