package com.ristorante.prova.entities;

public class Piatto {
    private int id;

    private String nome;
    private int prezzoCentesimi;
    private int quantita;

    public Piatto(String nome, int prezzoCentesimi, int quantita) {
        this.nome = nome;
        setPrezzoCentesimi(prezzoCentesimi);
        setQuantita(quantita);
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
        if (prezzoCentesimi <= 0) {
            throw new RuntimeException("prezzo negativo o 0");
        }

        this.prezzoCentesimi = prezzoCentesimi;
    }
    
    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        if (quantita <= 0) {
            throw new RuntimeException("quantita negativa o 0");
        }

        this.quantita = quantita;
    }    
}
