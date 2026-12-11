package com.test.finale.dto;

import java.util.List;

import com.test.finale.enums.Stato;

public class SpedizioneDto {
    private Long id;

    private DestinazioneDto destinazione;
    private List<ColloDto> colliDto;
    
    private Stato stato;

    public SpedizioneDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DestinazioneDto getDestinazioneDto() {
        return destinazione;
    }

    public void setDestinazioneDto(DestinazioneDto destinazione) {
        this.destinazione = destinazione;
    }

    public String getStato() {
        return stato.name();
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }

    public List<ColloDto> getColliDto() {
        return colliDto;
    }

    public void setColliDto(List<ColloDto> colliDto) {
        this.colliDto = colliDto;
    }
}
