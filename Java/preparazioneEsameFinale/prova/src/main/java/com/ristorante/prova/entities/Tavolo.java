package com.ristorante.prova.entities;

public class Tavolo {
    private int id;

    private String denom;
    private int posti;
    
    public Tavolo(String denom, int posti) {
        this.denom = denom;
        setPosti(posti);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDenom() {
        return denom;
    }

    public void setDenom(String denom) {
        this.denom = denom;
    }

    public int getPosti() {
        return posti;
    }

    public void setPosti(int posti) {
        if (posti <= 0) {
            throw new RuntimeException("Numero di posti negativo o 0");
        }

        this.posti = posti;
    }
}
