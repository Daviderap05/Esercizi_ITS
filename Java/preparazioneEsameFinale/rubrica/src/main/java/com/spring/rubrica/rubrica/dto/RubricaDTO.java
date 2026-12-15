package com.spring.rubrica.rubrica.dto;

import java.util.ArrayList;
import java.util.List;

public class RubricaDTO {
    private int id;
    private String proprietario;
    private int annoCreazione;
    private List<ContattoDTO> listaContatti = new ArrayList<>();

    // nel dto conviene tenere solo quello a 0 elementi
    public RubricaDTO() {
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

    public List<ContattoDTO> getListaContatti() {
        return listaContatti;
    }

    public void setListaContatti(List<ContattoDTO> listaContatti) {
        this.listaContatti = listaContatti;
    }
}


