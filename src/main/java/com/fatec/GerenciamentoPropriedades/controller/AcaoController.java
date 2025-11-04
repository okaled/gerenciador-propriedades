package com.fatec.GerenciamentoPropriedades.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fatec.GerenciamentoPropriedades.model.Acao;
import com.fatec.GerenciamentoPropriedades.model.Ativo;
import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.service.AcaoService;
import com.fatec.GerenciamentoPropriedades.service.AtivoService;
import com.fatec.GerenciamentoPropriedades.service.PessoaService;

@Controller
@RequestMapping("/acoes")
public class AcaoController {

    @Autowired
    private AcaoService acaoService;

    @Autowired
    private PessoaService pessoaService;

    @Autowired
    private AtivoService ativoService;

    @GetMapping("/portfolio/{pessoaId}")
    public String portfolio(@PathVariable Long pessoaId, Model model) {
        Optional<Pessoa> pessoaOpt = pessoaService.buscarPorId(pessoaId);
        if (pessoaOpt.isEmpty()) {
            return "redirect:/pessoas";
        }
        Pessoa pessoa = pessoaOpt.get();
        List<Acao> acoes = acaoService.listarPorProprietario(pessoaId);

        BigDecimal totalInvestido = acoes.stream()
                .map(acao -> acao.getValorPago().multiply(new BigDecimal(acao.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal valorAtualPortfolio = acoes.stream()
                .map(acao -> {
                    BigDecimal valorAtualPorAcao = ativoService.calcularValorPorAcao(acao.getAtivo());
                    return valorAtualPorAcao.multiply(new BigDecimal(acao.getQuantidade()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("pessoa", pessoa);
        model.addAttribute("acoes", acoes);
        model.addAttribute("totalInvestido", totalInvestido);
        model.addAttribute("valorAtualPortfolio", valorAtualPortfolio);

        return "acoes/portfolio";
    }

    @GetMapping("/mercado")
    public String mercado(Model model) {
        List<Ativo> ativosDisponiveis = ativoService.buscarDisponiveis();
        List<Pessoa> pessoas = pessoaService.listarTodas();

        Map<Long, BigDecimal> valoresPorAcao = ativosDisponiveis.stream()
                .collect(Collectors.toMap(
                        Ativo::getId,
                        ativoService::calcularValorPorAcao
                ));

        model.addAttribute("ativosDisponiveis", ativosDisponiveis);
        model.addAttribute("pessoas", pessoas);
        model.addAttribute("valoresPorAcao", valoresPorAcao);

        return "acoes/mercado";
    }

    @PostMapping("/comprar")
    public String comprarAcoes(@RequestParam Long pessoaId,
                             @RequestParam Long ativoId,
                             @RequestParam Integer quantidade,
                             RedirectAttributes redirectAttributes) {
        try {
            Acao acao = acaoService.comprarAcoes(pessoaId, ativoId, quantidade);
            redirectAttributes.addFlashAttribute("sucesso", 
                "Compra realizada com sucesso! " + quantidade + " ações adquiridas.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro na compra: " + e.getMessage());
        }
        return "redirect:/acoes/portfolio/" + pessoaId;
    }

    @PostMapping("/vender")
    public String venderAcoes(@RequestParam Long acaoId,
                            @RequestParam Integer quantidade,
                            RedirectAttributes redirectAttributes) {
        try {
            BigDecimal valorVenda = acaoService.venderAcoes(acaoId, quantidade);
            redirectAttributes.addFlashAttribute("sucesso", 
                "Venda realizada com sucesso! Valor recebido: R$ " + valorVenda);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro na venda: " + e.getMessage());
        }
        return "redirect:/acoes/mercado";
    }

    @GetMapping("/detalhes/{ativoId}")
    public String detalhesAtivo(@PathVariable Long ativoId, Model model) {
        Optional<Ativo> ativo = ativoService.buscarPorId(ativoId);
        if (ativo.isPresent()) {
            List<Acao> acionistas = acaoService.listarPorAtivo(ativoId);
            BigDecimal valorPorAcao = ativoService.calcularValorPorAcao(ativo.get());
            
            model.addAttribute("ativo", ativo.get());
            model.addAttribute("acionistas", acionistas);
            model.addAttribute("valorPorAcao", valorPorAcao);
            
            return "acoes/detalhes-ativo";
        }
        return "redirect:/acoes/mercado";
    }
}
