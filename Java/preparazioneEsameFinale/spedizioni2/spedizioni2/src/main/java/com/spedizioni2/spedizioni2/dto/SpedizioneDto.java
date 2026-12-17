package com.spedizioni2.spedizioni2.dto;

import java.util.List;

import com.spedizioni2.spedizioni2.enums.Stato;

public class SpedizioneDto {
    private int id;

    private DestinazioneDto dest;
    private List<ColloDto> colli;

    private Stato stato;

    public SpedizioneDto(DestinazioneDto dest) {
        this.dest = dest;
    }

    public SpedizioneDto(DestinazioneDto dest, List<ColloDto> colli) {
        this.dest = dest;
        this.colli = colli;
    }

    public SpedizioneDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public DestinazioneDto getDest() {
        return dest;
    }

    public void setDest(DestinazioneDto dest) {
        this.dest = dest;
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
