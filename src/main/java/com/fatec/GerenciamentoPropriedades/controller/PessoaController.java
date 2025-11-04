package com.fatec.GerenciamentoPropriedades.controller;

import java.math.BigDecimal;
import java.util.List;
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

import com.fatec.GerenciamentoPropriedades.model.Endereco;
import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.model.PessoaFisica;
import com.fatec.GerenciamentoPropriedades.model.PessoaJuridica;
import com.fatec.GerenciamentoPropriedades.model.QuadroSocietario;
import com.fatec.GerenciamentoPropriedades.model.TipoEndereco;
import com.fatec.GerenciamentoPropriedades.model.TipoPessoa;
import com.fatec.GerenciamentoPropriedades.service.PessoaService;
import com.fatec.GerenciamentoPropriedades.service.QuadroSocietarioService;

@Controller
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    @Autowired
    private QuadroSocietarioService quadroSocietarioService;

    @GetMapping
    public String listarPessoas(Model model) {
        List<Pessoa> pessoas = pessoaService.listarTodas();
        model.addAttribute("pessoas", pessoas);
        return "pessoas/list";
    }

    @GetMapping("/nova-fisica")
    public String novaPessoaFisica(Model model) {
        PessoaFisica p = new PessoaFisica();
        p.adicionarEndereco(new Endereco()); // Garante que a lista de endereços não está vazia
        model.addAttribute("pessoa", p);
        model.addAttribute("tiposEndereco", TipoEndereco.values());
        return "pessoas/formulario-fisica";
    }

    @GetMapping("/nova-juridica")
    public String novaPessoaJuridica(Model model) {
        PessoaJuridica p = new PessoaJuridica();
        p.adicionarEndereco(new Endereco()); // Garante que a lista de endereços não está vazia
        model.addAttribute("pessoa", p);
        model.addAttribute("tiposEndereco", TipoEndereco.values());
        return "pessoas/formulario-juridica";
    }

    @PostMapping("/salvar-fisica")
    public String salvarPessoaFisica(@ModelAttribute("pessoa") PessoaFisica pessoa,
                                   RedirectAttributes redirectAttributes) {
        try {
            // O endereço é adicionado à lista de endereços da pessoa no formulário.
            // Apenas definimos qual é o principal se ele foi preenchido.
            if (!pessoa.getEnderecos().isEmpty() && pessoa.getEnderecos().get(0).getLogradouro() != null) {
                pessoa.getEnderecos().get(0).setPrincipal(true);
            }
            pessoaService.salvar(pessoa);
            redirectAttributes.addFlashAttribute("sucesso", "Pessoa física salva com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao salvar pessoa: " + e.getMessage());
        }
        return "redirect:/pessoas";
    }

    @PostMapping("/salvar-juridica")
    public String salvarPessoaJuridica(@ModelAttribute("pessoa") PessoaJuridica pessoa,
                                     RedirectAttributes redirectAttributes) {
        try {
            if (!pessoa.getEnderecos().isEmpty() && pessoa.getEnderecos().get(0).getLogradouro() != null) {
                pessoa.getEnderecos().get(0).setPrincipal(true);
            }
            pessoaService.salvar(pessoa);
            redirectAttributes.addFlashAttribute("sucesso", "Pessoa jurídica salva com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao salvar pessoa: " + e.getMessage());
        }
        return "redirect:/pessoas";
    }

    @GetMapping("/detalhes/{id}")
    public String detalhesPessoa(@PathVariable Long id, Model model) {
        Optional<Pessoa> pessoa = pessoaService.buscarPorId(id);
        if (pessoa.isPresent()) {
            model.addAttribute("pessoa", pessoa.get());
            
            if (pessoa.get() instanceof PessoaJuridica) {
                List<QuadroSocietario> quadro = quadroSocietarioService.listarPorEmpresa(id);
                model.addAttribute("quadroSocietario", quadro);
            }
            
            return "pessoas/detalhes";
        }
        return "redirect:/pessoas";
    }

    @GetMapping("/quadro-societario/{empresaId}")
    public String gerenciarQuadroSocietario(@PathVariable Long empresaId, Model model) {
        Optional<Pessoa> empresa = pessoaService.buscarPorId(empresaId);
        if (empresa.isPresent() && empresa.get() instanceof PessoaJuridica) {
            model.addAttribute("empresa", empresa.get());
            model.addAttribute("quadroSocietario", quadroSocietarioService.listarPorEmpresa(empresaId));
            model.addAttribute("pessoasFisicas", pessoaService.buscarPorTipo(TipoPessoa.FISICA));
            model.addAttribute("novoSocio", new QuadroSocietario());
            return "pessoas/quadro-societario";
        }
        return "redirect:/pessoas";
    }

    @PostMapping("/adicionar-socio")
    public String adicionarSocio(@RequestParam Long empresaId,
                               @RequestParam Long socioId,
                               @RequestParam BigDecimal percentual,
                               @RequestParam String cargo,
                               @RequestParam(defaultValue = "false") Boolean podeRepresentar,
                               RedirectAttributes redirectAttributes) {
        try {
            Optional<Pessoa> empresaOpt = pessoaService.buscarPorId(empresaId);
            Optional<Pessoa> socioOpt = pessoaService.buscarPorId(socioId);
            
            if (empresaOpt.isPresent() && socioOpt.isPresent() &&
                empresaOpt.get() instanceof PessoaJuridica && socioOpt.get() instanceof PessoaFisica) {
                
                quadroSocietarioService.adicionarSocio(
                    (PessoaJuridica) empresaOpt.get(),
                    (PessoaFisica) socioOpt.get(),
                    percentual,
                    cargo,
                    podeRepresentar
                );
                
                redirectAttributes.addFlashAttribute("sucesso", "Sócio adicionado com sucesso!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao adicionar sócio: " + e.getMessage());
        }
        return "redirect:/pessoas/quadro-societario/" + empresaId;
    }

    @PostMapping("/deletar/{id}")
    public String deletarPessoa(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            pessoaService.deletar(id);
            redirectAttributes.addFlashAttribute("sucesso", "Pessoa deletada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao deletar pessoa: " + e.getMessage());
        }
        return "redirect:/pessoas";
    }
}