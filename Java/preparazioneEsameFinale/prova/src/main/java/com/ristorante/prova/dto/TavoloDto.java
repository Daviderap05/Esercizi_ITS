package com.ristorante.prova.dto;

public class TavoloDto {
    private int id;

    private String denom;
    private int posti;
    
    public TavoloDto(String denom, int posti) {
        this.denom = denom;
        this.posti = posti;
    }

    public TavoloDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDenom() {
        return denom;
    }

    public void setDenom(String denom) {
        this.denom = denom;
    }

    public int getPosti() {
        return posti;
    }

    public void setnPost(int posti) {
        this.posti = posti;
    }
}
