package com.finale2.spedizioni.entities;

import com.finale2.spedizioni.exceptions.classes.BadRequestException;

public class Collo {
    private int id;

    private String descr;
    private int peso;
    
    public Collo(String descr, int peso) {
        setPeso(peso);
        
        this.descr = descr;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        if (peso <= 0) {
            throw new BadRequestException("Peso non valido");
        }

        this.peso = peso;
    }
}
