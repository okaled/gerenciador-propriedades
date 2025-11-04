package com.fatec.GerenciamentoPropriedades.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fatec.GerenciamentoPropriedades.model.Ativo;
import com.fatec.GerenciamentoPropriedades.model.Categoria;
import com.fatec.GerenciamentoPropriedades.repository.AtivoRepository;

@Service
public class AtivoService {
    
    @Autowired
    private AtivoRepository ativoRepository;
    
    public List<Ativo> listarTodos() {
        return ativoRepository.findAll();
    }
    
    public Optional<Ativo> buscarPorId(Long id) {
        return ativoRepository.findById(id);
    }
    
    @Transactional
    public Ativo salvar(Ativo ativo) {
        // Se for um novo ativo, inicializa as ações disponíveis com o total de ações.
        if (ativo.getId() == null && ativo.getTotalAcoes() != null) {
            ativo.setAcoesDisponiveis(ativo.getTotalAcoes());
        }
        return ativoRepository.save(ativo);
    }
    
    @Transactional
    public void deletar(Long id) {
        ativoRepository.deleteById(id);
    }
    
    public List<Ativo> buscarPorCategoria(Categoria categoria) {
        return ativoRepository.findByCategorias(categoria);
    }
    
    public List<Ativo> buscarDisponiveis() {
        return ativoRepository.findByAcoesDisponiveisGreaterThan(0);
    }
    
    @Transactional
    public boolean reservarAcoes(Long ativoId, Integer quantidade) {
        Optional<Ativo> ativoOpt = ativoRepository.findById(ativoId);
        if (ativoOpt.isPresent()) {
            Ativo ativo = ativoOpt.get();
            if (ativo.getAcoesDisponiveis() >= quantidade) {
                ativo.setAcoesDisponiveis(ativo.getAcoesDisponiveis() - quantidade);
                ativoRepository.save(ativo);
                return true;
            }
        }
        return false;
    }
    
    @Transactional
    public void liberarAcoes(Long ativoId, Integer quantidade) {
        Optional<Ativo> ativoOpt = ativoRepository.findById(ativoId);
        if (ativoOpt.isPresent()) {
            Ativo ativo = ativoOpt.get();
            ativo.setAcoesDisponiveis(ativo.getAcoesDisponiveis() + quantidade);
            ativoRepository.save(ativo);
        }
    }
    
    public BigDecimal calcularValorPorAcao(Ativo ativo) {
        if (ativo.getValor() == null || ativo.getTotalAcoes() == null || ativo.getTotalAcoes() == 0) {
            return BigDecimal.ZERO;
        }
        return ativo.getValor().divide(BigDecimal.valueOf(ativo.getTotalAcoes()), 4, BigDecimal.ROUND_HALF_UP);
    }
}
