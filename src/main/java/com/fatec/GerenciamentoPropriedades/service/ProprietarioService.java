package com.fatec.GerenciamentoPropriedades.service;

import com.fatec.GerenciamentoPropriedades.model.Proprietario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProprietarioService {
    
    private List<Proprietario> proprietarios = new ArrayList<>();
    private Long nextId = 1L;
    
    @Autowired
    private PropriedadeService propriedadeService;
    
    public List<Proprietario> findAll() {
        return new ArrayList<>(proprietarios);
    }
    
    public Optional<Proprietario> findById(Long id) {
        return proprietarios.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    
    public Proprietario save(Proprietario proprietario) {
        if (proprietario.getId() == null) {
            // Verificar se há quotas disponíveis
            if (proprietario.getPropriedade().getQuotasDisponiveis() < proprietario.getQuotas()) {
                throw new RuntimeException("Quotas insuficientes disponíveis");
            }
            
            proprietario.setId(nextId++);
            // Diminuir quotas disponíveis
            propriedadeService.atualizarQuotasDisponiveis(
                proprietario.getPropriedade().getId(), 
                proprietario.getQuotas()
            );
            proprietarios.add(proprietario);
        } else {
            // Atualizar proprietário existente
            for (int i = 0; i < proprietarios.size(); i++) {
                if (proprietarios.get(i).getId().equals(proprietario.getId())) {
                    proprietarios.set(i, proprietario);
                    break;
                }
            }
        }
        return proprietario;
    }
    
    public void deleteById(Long id) {
        Optional<Proprietario> proprietario = findById(id);
        if (proprietario.isPresent()) {
            Proprietario prop = proprietario.get();
            // Devolver quotas para a propriedade
            prop.getPropriedade().setQuotasDisponiveis(
                prop.getPropriedade().getQuotasDisponiveis() + prop.getQuotas()
            );
            propriedadeService.save(prop.getPropriedade());
            
            proprietarios.removeIf(p -> p.getId().equals(id));
        }
    }
    
    public List<Proprietario> findByPessoaId(Long pessoaId) {
        return proprietarios.stream()
                .filter(p -> p.getPessoa().getId().equals(pessoaId))
                .collect(java.util.stream.Collectors.toList());
    }
    
    public List<Proprietario> findByPropriedadeId(Long propriedadeId) {
        return proprietarios.stream()
                .filter(p -> p.getPropriedade().getId().equals(propriedadeId))
                .collect(java.util.stream.Collectors.toList());
    }
}