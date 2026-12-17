package com.spedizioni2.spedizioni2.entities;

public class Destinazione {
    private int id;

    private String citta;

    public Destinazione(String citta) {
        this.citta = citta;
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
