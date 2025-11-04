package com.fatec.GerenciamentoPropriedades.controller;

import com.fatec.GerenciamentoPropriedades.model.*;
import com.fatec.GerenciamentoPropriedades.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/ativos")
public class AtivoController {

    @Autowired
    private AtivoService ativoService;

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarAtivos(Model model) {
        List<Ativo> ativos = ativoService.listarTodos();
        model.addAttribute("ativos", ativos);
        return "ativos/lista";
    }

    @GetMapping("/novo")
    public String novoAtivo(Model model) {
        Propriedade ativo = new Propriedade();
        ativo.setEndereco(new Endereco()); // Garante que o endereço não é nulo para o binding
        model.addAttribute("ativo", ativo);
        model.addAttribute("categorias", categoriaService.findAll());
        model.addAttribute("tiposEndereco", TipoEndereco.values());
        model.addAttribute("isMovel", false);
        return "ativos/formulario";
    }

    @GetMapping("/novo-movel")
    public String novoAtivoMovel(Model model) {
        AtivoMovel ativo = new AtivoMovel();
        ativo.setEndereco(new Endereco()); // Garante que o endereço não é nulo para o binding
        model.addAttribute("ativo", ativo);
        model.addAttribute("categorias", categoriaService.findAll());
        model.addAttribute("tiposEndereco", TipoEndereco.values());
        model.addAttribute("isMovel", true);
        return "ativos/formulario";
    }

    @PostMapping("/salvar-imovel")
    public String salvarImovel(@ModelAttribute("ativo") Propriedade ativo,
                             @RequestParam(required = false) List<Long> categoriaIds,
                             RedirectAttributes redirectAttributes) {
        return salvar(ativo, categoriaIds, redirectAttributes);
    }

    @PostMapping("/salvar-movel")
    public String salvarMovel(@ModelAttribute("ativo") AtivoMovel ativo,
                            @RequestParam(required = false) List<Long> categoriaIds,
                            RedirectAttributes redirectAttributes) {
        return salvar(ativo, categoriaIds, redirectAttributes);
    }

    private String salvar(Ativo ativo, List<Long> categoriaIds, RedirectAttributes redirectAttributes) {
        try {
            if (ativo.getEndereco() != null) {
                ativo.getEndereco().setTipo(TipoEndereco.ATIVO);
            }

            ativo.getCategorias().clear();
            if (categoriaIds != null && !categoriaIds.isEmpty()) {
                for (Long categoriaId : categoriaIds) {
                    Optional<Categoria> categoria = categoriaService.findById(categoriaId);
                    categoria.ifPresent(cat -> ativo.getCategorias().add(cat));
                }
            }

            ativoService.salvar(ativo);
            redirectAttributes.addFlashAttribute("sucesso", "Ativo salvo com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao salvar ativo: " + e.getMessage());
        }
        return "redirect:/ativos";
    }

    @GetMapping("/editar/{id}")
    public String editarAtivo(@PathVariable Long id, Model model) {
        Optional<Ativo> ativoOpt = ativoService.buscarPorId(id);
        if (ativoOpt.isPresent()) {
            Ativo ativo = ativoOpt.get();
            model.addAttribute("ativo", ativo);
            model.addAttribute("categorias", categoriaService.findAll());
            model.addAttribute("tiposEndereco", TipoEndereco.values());
            model.addAttribute("isMovel", ativo instanceof AtivoMovel);
            return "ativos/formulario";
        }
        return "redirect:/ativos";
    }

    @GetMapping("/detalhes/{id}")
    public String detalhesAtivo(@PathVariable Long id, Model model) {
        Optional<Ativo> ativo = ativoService.buscarPorId(id);
        if (ativo.isPresent()) {
            model.addAttribute("ativo", ativo.get());
            model.addAttribute("valorPorAcao", ativoService.calcularValorPorAcao(ativo.get()));
            return "ativos/detalhes";
        }
        return "redirect:/ativos";
    }

    @PostMapping("/deletar/{id}")
    public String deletarAtivo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ativoService.deletar(id);
            redirectAttributes.addFlashAttribute("sucesso", "Ativo deletado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao deletar ativo: " + e.getMessage());
        }
        return "redirect:/ativos";
    }
}
