package com.fatec.GerenciamentoPropriedades.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.model.Transacao;
import com.fatec.GerenciamentoPropriedades.service.PessoaService;
import com.fatec.GerenciamentoPropriedades.service.TransacaoService;

@Controller
@RequestMapping("/saldo")
public class SaldoController {

    @Autowired
    private PessoaService pessoaService;

    @Autowired
    private TransacaoService transacaoService;

    @GetMapping("/{pessoaId}")
    public String gerenciarSaldo(@PathVariable Long pessoaId, Model model) {
        Optional<Pessoa> pessoa = pessoaService.buscarPorId(pessoaId);
        if (pessoa.isPresent()) {
            model.addAttribute("pessoa", pessoa.get());
            
            // Últimas transações
            LocalDateTime inicio = LocalDateTime.now().minusDays(30);
            LocalDateTime fim = LocalDateTime.now();
            List<Transacao> transacoes = transacaoService.buscarExtratoPorPessoa(pessoaId, inicio, fim);
            model.addAttribute("transacoes", transacoes);
            
            return "saldo/gerenciar";
        }
        return "redirect:/pessoas";
    }

    @PostMapping("/depositar")
    public String depositar(@RequestParam Long pessoaId,
                          @RequestParam BigDecimal valor,
                          @RequestParam String descricao,
                          RedirectAttributes redirectAttributes) {
        try {
            pessoaService.depositar(pessoaId, valor, descricao);
            redirectAttributes.addFlashAttribute("sucesso", "Depósito realizado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao realizar depósito: " + e.getMessage());
        }
        return "redirect:/saldo/" + pessoaId;
    }

    @PostMapping("/sacar")
    public String sacar(@RequestParam Long pessoaId,
                       @RequestParam BigDecimal valor,
                       @RequestParam String descricao,
                       RedirectAttributes redirectAttributes) {
        try {
            pessoaService.sacar(pessoaId, valor, descricao);
            redirectAttributes.addFlashAttribute("sucesso", "Saque realizado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao realizar saque: " + e.getMessage());
        }
        return "redirect:/saldo/" + pessoaId;
    }

    @PostMapping("/transferir")
    public String transferir(@RequestParam Long remetenteId,
                           @RequestParam Long destinatarioId,
                           @RequestParam BigDecimal valor,
                           @RequestParam String descricao,
                           RedirectAttributes redirectAttributes) {
        try {
            pessoaService.transferir(remetenteId, destinatarioId, valor, descricao);
            redirectAttributes.addFlashAttribute("sucesso", "Transferência realizada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao realizar transferência: " + e.getMessage());
        }
        return "redirect:/saldo/" + remetenteId;
    }

    @GetMapping("/extrato/{pessoaId}")
    public String extrato(@PathVariable Long pessoaId,
                         @RequestParam(required = false) String periodo,
                         Model model) {
        Optional<Pessoa> pessoa = pessoaService.buscarPorId(pessoaId);
        if (pessoa.isPresent()) {
            model.addAttribute("pessoa", pessoa.get());
            
            LocalDateTime inicio, fim = LocalDateTime.now();
            
            switch (periodo != null ? periodo : "30") {
                case "7": inicio = fim.minusDays(7); break;
                case "90": inicio = fim.minusDays(90); break;
                case "365": inicio = fim.minusDays(365); break;
                default: inicio = fim.minusDays(30); break;
            }
            
            List<Transacao> transacoes = transacaoService.buscarExtratoPorPessoa(pessoaId, inicio, fim);
            model.addAttribute("transacoes", transacoes);
            model.addAttribute("periodo", periodo);
            
            return "saldo/extrato";
        }
        return "redirect:/pessoas";
    }
}
