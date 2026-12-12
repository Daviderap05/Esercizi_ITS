package com.test.finale.entities;

import com.test.finale.exceptions.classes.BadRequestException;

public class Collo {
    private static Long contId = 1L;

    private Long id;

    private String descrizione;
    private int peso;

    public Collo(String descrizione, int peso) {
        setPeso(peso);
        this.id = contId++;

        this.descrizione = descrizione;
    }

    public Long getId() {
        return id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        if (peso > 0) {
            this.peso = peso;
        } else {
            throw new BadRequestException("Errore inserire un intero positivo.");
        }
    }
}
