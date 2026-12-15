package com.spring.rubrica.rubrica.mapper;

import java.util.ArrayList;

import com.spring.rubrica.rubrica.dto.ContattoDTO;
import com.spring.rubrica.rubrica.dto.RubricaDTO;
import com.spring.rubrica.rubrica.entity.Contatto;
import com.spring.rubrica.rubrica.entity.Rubrica;

public class Mapper {

    // no attributi solo metodi statici (senza il bisogno di instanziarli)
    
    public static Contatto daContattoDTOAContatto(ContattoDTO dto) {
        return new Contatto(dto.getId(), dto.getNome(), dto.getCognome(), dto.getNumero(), dto.getGruppo(),
                dto.getDataNascita(), dto.isPreferito());
    }

    public static ContattoDTO daContattoAContattoDTO (Contatto entity) {
        ContattoDTO dto = new ContattoDTO();

        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCognome(entity.getCognome());
        dto.setNumero(entity.getNumero());
        dto.setGruppo(entity.getGruppo());
        dto.setDataNascita(entity.getDataNascita());
        dto.setPreferito(entity.isPreferito());

        return dto;
    }

    public static Rubrica daRubricaDTOARubrica(RubricaDTO dto) {
        // ArrayList perché toList() restituisce una lista immodificabile e poi ci aggiungiamo contatti
        return new Rubrica(dto.getId(), dto.getProprietario(), dto.getAnnoCreazione(),
                new ArrayList<>(dto.getListaContatti().stream().map(Mapper::daContattoDTOAContatto).toList()));
    }
    
    public static RubricaDTO daRubricaARubricaDTO (Rubrica entity){
        RubricaDTO dto = new RubricaDTO();

        dto.setId(entity.getId());
        dto.setProprietario(entity.getProprietario());
        dto.setAnnoCreazione(entity.getAnnoCreazione());

        dto.setListaContatti(entity.getListaContatti().stream().map(
            Mapper::daContattoAContattoDTO
        ).toList());

        return dto;
    }
}
