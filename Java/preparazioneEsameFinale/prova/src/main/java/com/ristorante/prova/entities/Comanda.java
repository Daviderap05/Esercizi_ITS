package com.ristorante.prova.entities;

import java.util.ArrayList;
import java.util.List;

import com.ristorante.prova.enums.Stato;

public class Comanda {
    private int id;

    private Tavolo tavolo;
    private List<Piatto> piatti = new ArrayList<>();

    private int coperti;
    private Stato stato = Stato.APERTA;

    public Comanda(Tavolo tavolo, List<Piatto> piatti, int coperti) {
        this.tavolo = tavolo;
        this.piatti = piatti;
        setCoperti(coperti);
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Tavolo getTavolo() {
        return tavolo;
    }

    public void setTavolo(Tavolo tavolo) {
        this.tavolo = tavolo;
    }

    public List<Piatto> getPiatti() {
        return piatti;
    }

    public void setPiatti(List<Piatto> piatti) {
        this.piatti = piatti;
    }

    public int getCoperti() {
        return coperti;
    }

    public void setCoperti(int coperti) {
        if (coperti <= 0) {
            throw new RuntimeException("coperti negativi o 0");
        }

        this.coperti = coperti;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }    
}
