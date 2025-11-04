package com.fatec.GerenciamentoPropriedades.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fatec.GerenciamentoPropriedades.model.Categoria;

@Service
public class CategoriaService {
    
    private List<Categoria> categorias = new ArrayList<>();
    private Long nextId = 1L;
    
    public List<Categoria> findAll() {
        return new ArrayList<>(categorias);
    }
    
    public Optional<Categoria> findById(Long id) {
        return categorias.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
    
    public Categoria save(Categoria categoria) {
        if (categoria.getId() == null) {
            categoria.setId(nextId++);
            categorias.add(categoria);
        } else {
            // Atualizar categoria existente
            for (int i = 0; i < categorias.size(); i++) {
                if (categorias.get(i).getId().equals(categoria.getId())) {
                    categorias.set(i, categoria);
                    break;
                }
            }
        }
        return categoria;
    }
    
    public void deleteById(Long id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }
    
    public List<Categoria> findByTipoContaining(String tipo) {
        return categorias.stream()
                .filter(c -> c.getTipo().toLowerCase().contains(tipo.toLowerCase()))
                .collect(java.util.stream.Collectors.toList());
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<Categoria> categorias) {
        this.categorias = categorias;
    }
}