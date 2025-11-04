package com.fatec.GerenciamentoPropriedades.controller;

import com.fatec.GerenciamentoPropriedades.model.Ativo;
import com.fatec.GerenciamentoPropriedades.model.Transacao;
import com.fatec.GerenciamentoPropriedades.repository.TransacaoRepository;
import com.fatec.GerenciamentoPropriedades.service.AtivoService;
import com.fatec.GerenciamentoPropriedades.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private AtivoService ativoService;

    @Autowired
    private PessoaService pessoaService;

    @Autowired
    private TransacaoRepository transacaoRepository;

    @GetMapping("/")
    public String index(Model model) {
        List<Ativo> ativos = ativoService.listarTodos();

        long totalAtivos = ativos.size();
        long totalClientes = pessoaService.listarTodas().size();

        int acoesDisponiveis = ativos.stream()
                .filter(ativo -> ativo.getAcoesDisponiveis() != null)
                .mapToInt(Ativo::getAcoesDisponiveis)
                .sum();

        BigDecimal valorTotalAtivos = ativos.stream()
                .map(Ativo::getValor)
                .filter(valor -> valor != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Busca as 10 últimas transações ordenadas por data
        List<Transacao> ultimasTransacoes = transacaoRepository.findTop10ByOrderByDataTransacaoDesc();

        model.addAttribute("totalAtivos", totalAtivos);
        model.addAttribute("totalClientes", totalClientes);
        model.addAttribute("acoesDisponiveis", acoesDisponiveis);
        model.addAttribute("valorTotalAtivos", valorTotalAtivos);
        model.addAttribute("ultimasTransacoes", ultimasTransacoes);

        return "index";
    }
}