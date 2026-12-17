package com.spedizioni2.spedizioni2.entities;

import com.spedizioni2.spedizioni2.exceptions.classes.BadRequestException;

public class Collo {
    private int id;

    private String descr;
    private int peso;
    
    public Collo(String descr, int peso) {
        this.descr = descr;
        setPeso(peso);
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
            throw new BadRequestException("Peso negativo o pari a 0");
        }

        this.peso = peso;
    }   
}
