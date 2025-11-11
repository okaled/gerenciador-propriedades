package com.fatec.GerenciamentoPropriedades.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/proprietarios")
public class ProprietarioController {
    
    @GetMapping
    public String list(Model model) {
        return "proprietario/list";
    }
}