package com.test.finale.entities;

public class Destinazione {
    private static Long contId = 1L;

    private Long id;
    private String citta;

    public Destinazione(String citta) {
        this.id = contId++;
        this.citta = citta;
    }

    public Long getId() {
        return id;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }
}
