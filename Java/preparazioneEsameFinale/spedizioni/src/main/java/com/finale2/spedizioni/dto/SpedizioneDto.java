package com.finale2.spedizioni.dto;

import java.util.List;

import com.finale2.spedizioni.enums.Stato;

public class SpedizioneDto {
    private int id;

    private DestinazioneDto destinazione;
    private List<ColloDto> colli;

    private Stato stato;

    public SpedizioneDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public DestinazioneDto getDestinazione() {
        return destinazione;
    }

    public void setDestinazione(DestinazioneDto destinazione) {
        this.destinazione = destinazione;
    }

    public List<ColloDto> getColli() {
        return colli;
    }

    public void setColli(List<ColloDto> colli) {
        this.colli = colli;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }
}
