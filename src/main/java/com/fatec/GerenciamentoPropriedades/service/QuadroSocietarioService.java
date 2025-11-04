package com.fatec.GerenciamentoPropriedades.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fatec.GerenciamentoPropriedades.model.PessoaFisica;
import com.fatec.GerenciamentoPropriedades.model.PessoaJuridica;
import com.fatec.GerenciamentoPropriedades.model.QuadroSocietario;
import com.fatec.GerenciamentoPropriedades.repository.QuadroSocietarioRepository;

@Service
public class QuadroSocietarioService {
    
    @Autowired
    private QuadroSocietarioRepository quadroSocietarioRepository;
    
    @Transactional
    public QuadroSocietario adicionarSocio(PessoaJuridica empresa, PessoaFisica socio, 
                                          BigDecimal percentual, String cargo, Boolean podeRepresentar) throws Exception {
        
        // Validar se o percentual total não ultrapassa 100%
        BigDecimal totalAtual = calcularPercentualTotal(empresa.getId());
        if (totalAtual.add(percentual).compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new Exception("Percentual total não pode ultrapassar 100%");
        }
        
        QuadroSocietario qs = new QuadroSocietario(empresa, socio, percentual);
        qs.setCargo(cargo);
        qs.setPodeRepresentar(podeRepresentar);
        
        return quadroSocietarioRepository.save(qs);
    }
    
    public List<QuadroSocietario> listarPorEmpresa(Long empresaId) {
        return quadroSocietarioRepository.findByPessoaJuridicaId(empresaId);
    }
    
    public List<PessoaFisica> listarRepresentantesLegais(Long empresaId) {
        // Versão simplificada sem query customizada
        List<QuadroSocietario> representantes = quadroSocietarioRepository.findByPessoaJuridicaIdAndPodeRepresentarTrue(empresaId);
        return representantes.stream()
            .map(QuadroSocietario::getSocio)
            .collect(Collectors.toList());
    }
    
    public BigDecimal calcularPercentualTotal(Long empresaId) {
        // Versão simplificada sem query customizada
        List<QuadroSocietario> quadro = quadroSocietarioRepository.findByPessoaJuridicaId(empresaId);
        return quadro.stream()
            .map(QuadroSocietario::getPercentualParticipacao)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    @Transactional
    public void removerSocio(Long quadroSocietarioId) {
        quadroSocietarioRepository.deleteById(quadroSocietarioId);
    }
}
