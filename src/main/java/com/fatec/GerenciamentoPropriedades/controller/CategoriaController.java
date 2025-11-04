package com.fatec.GerenciamentoPropriedades.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fatec.GerenciamentoPropriedades.model.Categoria;
import com.fatec.GerenciamentoPropriedades.service.CategoriaService;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    
    @Autowired
    private CategoriaService categoriaService;
    
    @GetMapping
    public String list(@RequestParam(required = false) String search, Model model) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("categorias", categoriaService.findByTipoContaining(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("categorias", categoriaService.findAll());
        }
        return "categoria/list";
    }
    
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria/form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Categoria> categoria = categoriaService.findById(id);
        if (categoria.isPresent()) {
            model.addAttribute("categoria", categoria.get());
            return "categoria/form";
        } else {
            redirectAttributes.addFlashAttribute("error", "Categoria não encontrada!");
            return "redirect:/categorias";
        }
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Categoria categoria, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.save(categoria);
            String message = "Categoria salva com sucesso!";
            redirectAttributes.addFlashAttribute("success", message);
            return "redirect:/categorias";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao salvar categoria: " + e.getMessage());
            return "redirect:/categorias";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Categoria excluída com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao excluir categoria: " + e.getMessage());
        }
        return "redirect:/categorias";
    }
}