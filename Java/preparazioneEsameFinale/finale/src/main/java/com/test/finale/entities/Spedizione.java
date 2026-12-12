package com.test.finale.entities;

import java.util.ArrayList;
import java.util.List;

import com.test.finale.enums.Stato;

public class Spedizione {
    private Long id;

    private Destinazione destinazione;
    private List<Collo> colli = new ArrayList<>();
    
    private Stato stato = Stato.APERTA;

    public Spedizione(Destinazione destinazione, List<Collo> colli) {
        this.destinazione = destinazione;
        this.colli = colli;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Destinazione getDestinazione() {
        return destinazione;
    }

    public void setDestinazione(Destinazione destinazione) {
        this.destinazione = destinazione;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }

    public List<Collo> getColli() {
        return colli;
    }

    public void setColli(List<Collo> colli) {
        this.colli = colli;
    }
}
