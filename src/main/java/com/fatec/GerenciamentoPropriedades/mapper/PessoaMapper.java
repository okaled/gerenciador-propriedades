package com.fatec.GerenciamentoPropriedades.mapper;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.fatec.GerenciamentoPropriedades.dto.PessoaDTO;
import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.model.PessoaFisica;
import com.fatec.GerenciamentoPropriedades.model.PessoaJuridica;

@Component
public class PessoaMapper {

    public PessoaDTO toDTO(Pessoa pessoa) {
        if (pessoa == null) return null;
        
        PessoaDTO dto = new PessoaDTO();
        dto.setId(pessoa.getId());
        dto.setNome(pessoa.getNome());
        dto.setTelefone(pessoa.getTelefone());
        dto.setEmail(pessoa.getEmail());
        dto.setTipo(pessoa.getTipo());

        if (pessoa instanceof PessoaFisica) {
            PessoaFisica pf = (PessoaFisica) pessoa;
            dto.setCpf(pf.getCpf());
            dto.setRg(pf.getRg());
        } else if (pessoa instanceof PessoaJuridica) {
            PessoaJuridica pj = (PessoaJuridica) pessoa;
            dto.setCnpj(pj.getCnpj());
            dto.setInscricaoEstadual(pj.getInscricaoEstadual());
            dto.setRazaoSocial(pj.getRazaoSocial());
        }

        return dto;
    }

    public Pessoa toEntity(PessoaDTO dto) {
        if (dto == null) return null;

        Pessoa pessoa;
        switch (dto.getTipo()) {
            case FISICA:
                PessoaFisica pf = new PessoaFisica();
                pf.setCpf(dto.getCpf());
                pf.setRg(dto.getRg());
                pessoa = pf;
                break;
            case JURIDICA:
                PessoaJuridica pj = new PessoaJuridica();
                pj.setCnpj(dto.getCnpj());
                pj.setInscricaoEstadual(dto.getInscricaoEstadual());
                pj.setRazaoSocial(dto.getRazaoSocial());
                pessoa = pj;
                break;
            default:
                throw new IllegalArgumentException("Tipo de pessoa inválido: " + dto.getTipo());
        }

        pessoa.setId(dto.getId());
        pessoa.setNome(dto.getNome());
        pessoa.setTelefone(dto.getTelefone());
        pessoa.setEmail(dto.getEmail());
        pessoa.setTipo(dto.getTipo());

        return pessoa;
    }

    public List<PessoaDTO> toDTOList(List<Pessoa> pessoas) {
        return pessoas.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}