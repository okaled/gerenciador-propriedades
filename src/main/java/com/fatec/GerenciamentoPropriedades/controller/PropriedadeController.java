package com.fatec.GerenciamentoPropriedades.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/propriedades")
public class PropriedadeController {
    
    @GetMapping
    public String list(Model model) {
        System.out.println("PropriedadeController - método list chamado");
        return "propriedade/list";
    }
}