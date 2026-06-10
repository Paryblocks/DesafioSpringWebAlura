package com.desafio.screenmatch.frases.service;

import com.desafio.screenmatch.frases.dto.FraseDTO;
import com.desafio.screenmatch.frases.model.Frase;
import com.desafio.screenmatch.frases.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraseService {

    @Autowired
    private FraseRepository repository;

    public FraseDTO getRandomQuote() {
        Frase f = repository.getRandomQuote();
        return new FraseDTO(f.getTitulo(), f.getFrase(), f.getPersonagem(), f.getPoster());
    }
}
