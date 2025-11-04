package com.fatec.GerenciamentoPropriedades.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fatec.GerenciamentoPropriedades.model.Acao;
import com.fatec.GerenciamentoPropriedades.model.Ativo;
import com.fatec.GerenciamentoPropriedades.model.AtivoMovel;
import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.model.PessoaJuridica;
import com.fatec.GerenciamentoPropriedades.repository.AcaoRepository;

@Service
public class AcaoService {
    
    @Autowired
    private AcaoRepository acaoRepository;
    
    @Autowired
    @Lazy
    private AtivoService ativoService;
    
    @Autowired
    @Lazy
    private PessoaService pessoaService;
    
    @Autowired
    @Lazy
    private TransacaoService transacaoService;
    
    public List<Acao> listarPorProprietario(Long pessoaId) {
        return acaoRepository.findByProprietarioId(pessoaId);
    }
    
    public List<Acao> listarPorAtivo(Long ativoId) {
        return acaoRepository.findByAtivoId(ativoId);
    }
    
    @Transactional
    public Acao comprarAcoes(Long pessoaId, Long ativoId, Integer quantidade) throws Exception {
        Optional<Pessoa> pessoaOpt = pessoaService.buscarPorId(pessoaId);
        Optional<Ativo> ativoOpt = ativoService.buscarPorId(ativoId);
        
        if (!pessoaOpt.isPresent()) {
            throw new Exception("Pessoa não encontrada");
        }
        
        if (!ativoOpt.isPresent()) {
            throw new Exception("Ativo não encontrado");
        }
        
        Pessoa pessoa = pessoaOpt.get();
        Ativo ativo = ativoOpt.get();

        if (pessoa instanceof PessoaJuridica && ativo instanceof AtivoMovel) {
            throw new Exception("Pessoas jurídicas não podem adquirir ativos móveis diretamente. Use um representante legal.");
        }
        
        // Verifica se há ações disponíveis
        if (ativo.getAcoesDisponiveis() < quantidade) {
            throw new Exception("Não há ações suficientes disponíveis");
        }
        
        // Calcula valor total
        BigDecimal valorPorAcao = ativoService.calcularValorPorAcao(ativo);
        BigDecimal valorTotal = valorPorAcao.multiply(BigDecimal.valueOf(quantidade));
        
        // Verifica saldo
        if (!pessoa.temSaldoSuficiente(valorTotal)) {
            throw new Exception("Saldo insuficiente");
        }
        
        // Realiza a transação
        pessoa.sacar(valorTotal);
        ativoService.reservarAcoes(ativoId, quantidade);
        
        // Cria a ação
        Acao acao = new Acao(pessoa, ativo, quantidade, valorPorAcao);
        acao.setValorPago(valorTotal);
        acao = acaoRepository.save(acao);
        
        // Salva pessoa atualizada
        pessoaService.salvar(pessoa);
        
        // Registra transação
        transacaoService.registrarCompraAcoes(pessoa, ativo, quantidade, valorTotal);
        
        return acao;
    }
    
    @Transactional
    public BigDecimal venderAcoes(Long acaoId, Integer quantidadeVenda) throws Exception {
        Optional<Acao> acaoOpt = acaoRepository.findById(acaoId);
        
        if (!acaoOpt.isPresent()) {
            throw new Exception("Ação não encontrada");
        }
        
        Acao acao = acaoOpt.get();
        
        if (acao.getQuantidade() < quantidadeVenda) {
            throw new Exception("Quantidade de venda maior que a possuída");
        }
        
        // Calcula valor de venda (valor atual de mercado)
        BigDecimal valorAtualPorAcao = ativoService.calcularValorPorAcao(acao.getAtivo());
        BigDecimal valorVenda = valorAtualPorAcao.multiply(BigDecimal.valueOf(quantidadeVenda));
        
        // Atualiza saldo da pessoa
        acao.getProprietario().depositar(valorVenda);
        pessoaService.salvar(acao.getProprietario());
        
        // Libera ações no ativo
        ativoService.liberarAcoes(acao.getAtivo().getId(), quantidadeVenda);
        
        // Atualiza ou remove a ação
        if (acao.getQuantidade().equals(quantidadeVenda)) {
            // Venda total - remove a ação
            acaoRepository.delete(acao);
        } else {
            // Venda parcial - atualiza quantidade
            acao.setQuantidade(acao.getQuantidade() - quantidadeVenda);
            acaoRepository.save(acao);
        }
        
        // Registra transação
        transacaoService.registrarVendaAcoes(acao.getProprietario(), acao.getAtivo(), quantidadeVenda, valorVenda);
        
        return valorVenda;
    }
    
    public BigDecimal calcularValorTotalAcoes(Long pessoaId) {
        List<Acao> acoes = listarPorProprietario(pessoaId);
        return acoes.stream()
            .map(acao -> {
                BigDecimal valorAtual = ativoService.calcularValorPorAcao(acao.getAtivo());
                return valorAtual.multiply(BigDecimal.valueOf(acao.getQuantidade()));
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public List<Acao> buscarAcoesPorPessoaEAtivo(Long pessoaId, Long ativoId) {
        return acaoRepository.findByProprietarioIdAndAtivoId(pessoaId, ativoId);
    }
}
