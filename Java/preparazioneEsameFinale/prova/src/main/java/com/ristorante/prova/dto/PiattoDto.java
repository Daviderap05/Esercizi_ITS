package com.ristorante.prova.dto;

public class PiattoDto {
    private int id;

    private String nome;
    private int prezzoCentesimi;
    private int quantita;

    public PiattoDto(String nome, int prezzoCentesimi, int quantita) {
        this.nome = nome;
        this.prezzoCentesimi = prezzoCentesimi;
        this.quantita = quantita;
    }

    public PiattoDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPrezzoCentesimi() {
        return prezzoCentesimi;
    }

    public void setPrezzoCentesimi(int prezzoCentesimi) {
        this.prezzoCentesimi = prezzoCentesimi;
    }
    
    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }    
}
