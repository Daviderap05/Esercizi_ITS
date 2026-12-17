package com.spedizioni2.spedizioni2.dto;

public class ColloDto {
    private int id;

    private String descr;
    private int peso;
    
    public ColloDto(String descr, int peso) {
        this.descr = descr;
        this.peso = peso;
    }

    public ColloDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {        
        this.peso = peso;
    }   
}
