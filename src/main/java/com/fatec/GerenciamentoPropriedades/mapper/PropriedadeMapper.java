package com.fatec.GerenciamentoPropriedades.mapper;

import com.fatec.GerenciamentoPropriedades.dto.PropriedadeDTO;
import com.fatec.GerenciamentoPropriedades.model.Propriedade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PropriedadeMapper {

    @Autowired
    private CategoriaMapper categoriaMapper;

    public PropriedadeDTO toDTO(Propriedade propriedade) {
        if (propriedade == null) return null;
        
        PropriedadeDTO dto = new PropriedadeDTO();
        dto.setId(propriedade.getId());
        dto.setValor(propriedade.getValor());
        dto.setQuotas(propriedade.getQuotas());
        dto.setQuotasDisponiveis(propriedade.getQuotasDisponiveis());
        
        if (propriedade.getCategoria() != null) {
            dto.setCategoria(categoriaMapper.toDTO(propriedade.getCategoria()));
        }

        return dto;
    }

    public Propriedade toEntity(PropriedadeDTO dto) {
        if (dto == null) return null;
        
        Propriedade propriedade = new Propriedade();
        propriedade.setId(dto.getId());
        propriedade.setValor(dto.getValor());
        propriedade.setQuotas(dto.getQuotas());
        propriedade.setQuotasDisponiveis(dto.getQuotasDisponiveis());

        if (dto.getCategoria() != null) {
            propriedade.setCategoria(categoriaMapper.toEntity(dto.getCategoria()));
        }

        return propriedade;
    }

    public List<PropriedadeDTO> toDTOList(List<Propriedade> propriedades) {
        return propriedades.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}