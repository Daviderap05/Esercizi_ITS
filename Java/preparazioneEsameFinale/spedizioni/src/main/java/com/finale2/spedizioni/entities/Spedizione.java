package com.finale2.spedizioni.entities;

import java.util.ArrayList;
import java.util.List;

import com.finale2.spedizioni.enums.Stato;

public class Spedizione {
    private int id;

    private Destinazione destinazione;
    private List<Collo> colli = new ArrayList<>();

    private Stato stato = Stato.APERTA;

    public Spedizione(Destinazione destinazione, List<Collo> colli) {
        this.destinazione = destinazione;
        this.colli = colli;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Destinazione getDestinazione() {
        return destinazione;
    }

    public void setDestinazione(Destinazione destinazione) {
        this.destinazione = destinazione;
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
