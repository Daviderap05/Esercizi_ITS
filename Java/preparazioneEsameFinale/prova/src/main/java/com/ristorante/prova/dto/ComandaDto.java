package com.ristorante.prova.dto;

import java.util.List;

import com.ristorante.prova.enums.Stato;

public class ComandaDto {
    private int id;

    private TavoloDto tavolo;
    private List<PiattoDto> piatti;

    private int coperti;
    private Stato stato;

    public ComandaDto(TavoloDto tavolo, List<PiattoDto> piatti, int coperti) {
        this.tavolo = tavolo;
        this.piatti = piatti;
        this.coperti = coperti;
    }
    
    public ComandaDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TavoloDto getTavolo() {
        return tavolo;
    }

    public void setTavolo(TavoloDto tavolo) {
        this.tavolo = tavolo;
    }

    public List<PiattoDto> getPiatti() {
        return piatti;
    }

    public void setPiatti(List<PiattoDto> piatti) {
        this.piatti = piatti;
    }

    public int getCoperti() {
        return coperti;
    }

    public void setCoperti(int coperti) {
        this.coperti = coperti;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }    
}
