package com.fatec.GerenciamentoPropriedades.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.fatec.GerenciamentoPropriedades.dto.CategoriaDTO;
import com.fatec.GerenciamentoPropriedades.model.Categoria;

@Component
public class CategoriaMapper {

    public CategoriaDTO toDTO(Categoria categoria) {
        if (categoria == null) return null;
        
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(categoria.getId());
        dto.setTipo(categoria.getTipo());
        dto.setDescricao(categoria.getDescricao());
        
        return dto;
    }

    public Categoria toEntity(CategoriaDTO dto) {
        if (dto == null) return null;
        
        Categoria categoria = new Categoria();
        categoria.setId(dto.getId());
        categoria.setTipo(dto.getTipo());
        categoria.setDescricao(dto.getDescricao());

        return categoria;
    }

    public List<CategoriaDTO> toDTOList(List<Categoria> categorias) {
        return categorias.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<Categoria> toEntityList(List<CategoriaDTO> dtos) {
        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}