package com.spring.rubrica.rubrica.entity;

import java.util.ArrayList;
import java.util.List;

public class Rubrica {
    private int id;
    private String proprietario;
    private int annoCreazione;
    private List<Contatto> listaContatti = new ArrayList<>();

    public Rubrica() {
    }

    public Rubrica(int id, String proprietario, int annoCreazione, List<Contatto> listaContatti) {
        this.id = id;
        this.proprietario = proprietario;
        this.annoCreazione = annoCreazione;
        this.listaContatti = listaContatti;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public int getAnnoCreazione() {
        return annoCreazione;
    }

    public void setAnnoCreazione(int annoCreazione) {
        this.annoCreazione = annoCreazione;
    }

    public List<Contatto> getListaContatti() {
        return listaContatti;
    }

    public void setListaContatti(List<Contatto> listaContatti) {
        this.listaContatti = listaContatti;
    }
}


