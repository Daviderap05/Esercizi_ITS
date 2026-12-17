package com.spedizioni2.spedizioni2.entities;

import java.util.ArrayList;
import java.util.List;

import com.spedizioni2.spedizioni2.enums.Stato;

public class Spedizione {
    private int id;

    private Destinazione dest;
    private List<Collo> colli = new ArrayList<>();

    private Stato stato = Stato.APERTA;

    public Spedizione(Destinazione dest) {
        this.dest = dest;
    }

    public Spedizione(Destinazione dest, List<Collo> colli) {
        this.dest = dest;
        this.colli = colli;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Destinazione getDest() {
        return dest;
    }

    public void setDest(Destinazione dest) {
        this.dest = dest;
    }

    public List<Collo> getColli() {
        return colli;
    }

    public void setColli(List<Collo> colli) {
        this.colli = colli;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }
}
