package com.desafio.screenmatch.frases.controller;

import com.desafio.screenmatch.frases.dto.FraseDTO;
import com.desafio.screenmatch.frases.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/series/frases")
public class FraseController {

    @Autowired
    private FraseService service;

    @GetMapping
    public FraseDTO getRandomQuote(){
        return service.getRandomQuote();
    }
}
