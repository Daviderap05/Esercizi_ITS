package com.spedizioni2.spedizioni2.dto;

public class DestinazioneDto {
    private int id;

    private String citta;

    public DestinazioneDto(String citta) {
        this.citta = citta;
    }

    public DestinazioneDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }
}
