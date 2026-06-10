package com.desafio.screenmatch.frases.repository;

import com.desafio.screenmatch.frases.model.Frase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FraseRepository extends JpaRepository<Frase, Long> {

    @Query("SELECT f FROM Frase f ORDER BY random() LIMIT 1")
    Frase getRandomQuote();
}
