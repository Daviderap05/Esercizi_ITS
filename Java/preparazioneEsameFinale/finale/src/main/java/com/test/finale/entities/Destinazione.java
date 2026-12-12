package com.test.finale.entities;

public class Destinazione {

    private Long id;
    private String citta;

    public Destinazione(String citta) {
        this.citta = citta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
        
    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }
}
