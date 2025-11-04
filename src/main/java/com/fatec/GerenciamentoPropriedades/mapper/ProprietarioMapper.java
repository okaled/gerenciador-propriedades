package com.fatec.GerenciamentoPropriedades.mapper;

import com.fatec.GerenciamentoPropriedades.dto.ProprietarioDTO;
import com.fatec.GerenciamentoPropriedades.model.Proprietario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProprietarioMapper {

    @Autowired
    private PessoaMapper pessoaMapper;

    @Autowired
    private PropriedadeMapper propriedadeMapper;

    public ProprietarioDTO toDTO(Proprietario proprietario) {
        if (proprietario == null) return null;
        
        ProprietarioDTO dto = new ProprietarioDTO();
        dto.setId(proprietario.getId());
        dto.setQuotas(proprietario.getQuotas());
        
        if (proprietario.getPessoa() != null) {
            dto.setPessoa(pessoaMapper.toDTO(proprietario.getPessoa()));
        }
        
        if (proprietario.getPropriedade() != null) {
            dto.setPropriedade(propriedadeMapper.toDTO(proprietario.getPropriedade()));
        }

        return dto;
    }

    public Proprietario toEntity(ProprietarioDTO dto) {
        if (dto == null) return null;
        
        Proprietario proprietario = new Proprietario();
        proprietario.setId(dto.getId());
        proprietario.setQuotas(dto.getQuotas());
        
        if (dto.getPessoa() != null) {
            proprietario.setPessoa(pessoaMapper.toEntity(dto.getPessoa()));
        }
        
        if (dto.getPropriedade() != null) {
            proprietario.setPropriedade(propriedadeMapper.toEntity(dto.getPropriedade()));
        }

        return proprietario;
    }

    public List<ProprietarioDTO> toDTOList(List<Proprietario> proprietarios) {
        return proprietarios.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}