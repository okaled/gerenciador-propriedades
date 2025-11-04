package com.fatec.GerenciamentoPropriedades.service;

import com.fatec.GerenciamentoPropriedades.model.Propriedade;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PropriedadeService {
    
    private List<Propriedade> propriedades = new ArrayList<>();
    private Long nextId = 1L;
    
    public List<Propriedade> findAll() {
        return new ArrayList<>(propriedades);
    }
    
    public Optional<Propriedade> findById(Long id) {
        return propriedades.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    
    public Propriedade save(Propriedade propriedade) {
        if (propriedade.getId() == null) {
            propriedade.setId(nextId++);
            // Se é nova propriedade, quotas disponíveis = total de quotas
            if (propriedade.getQuotasDisponiveis() == null) {
                propriedade.setQuotasDisponiveis(propriedade.getQuotas());
            }
            propriedades.add(propriedade);
        } else {
            // Atualizar propriedade existente
            for (int i = 0; i < propriedades.size(); i++) {
                if (propriedades.get(i).getId().equals(propriedade.getId())) {
                    propriedades.set(i, propriedade);
                    break;
                }
            }
        }
        return propriedade;
    }
    
    public void deleteById(Long id) {
        propriedades.removeIf(p -> p.getId().equals(id));
    }
    
    public List<Propriedade> findPropriedadesDisponiveis() {
        return propriedades.stream()
                .filter(p -> p.getQuotasDisponiveis() > 0)
                .collect(java.util.stream.Collectors.toList());
    }
    
    public List<Propriedade> findByValorBetween(BigDecimal valorMin, BigDecimal valorMax) {
        return propriedades.stream()
                .filter(p -> p.getValor().compareTo(valorMin) >= 0 && p.getValor().compareTo(valorMax) <= 0)
                .collect(java.util.stream.Collectors.toList());
    }
    
    public boolean atualizarQuotasDisponiveis(Long propriedadeId, Integer quotasVendidas) {
        Optional<Propriedade> optPropriedade = findById(propriedadeId);
        if (optPropriedade.isPresent()) {
            Propriedade propriedade = optPropriedade.get();
            int novasQuotasDisponiveis = propriedade.getQuotasDisponiveis() - quotasVendidas;
            if (novasQuotasDisponiveis >= 0) {
                propriedade.setQuotasDisponiveis(novasQuotasDisponiveis);
                save(propriedade);
                return true;
            }
        }
        return false;
    }
}