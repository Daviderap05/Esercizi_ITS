package com.finale2.spedizioni.entities;

public class Destinazione {
    private int id;
    
    private String città;

    public Destinazione(String città) {
        this.città = città;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCittà() {
        return città;
    }

    public void setCittà(String città) {
        this.città = città;
    }
}
