package com.spring.rubrica.rubrica.service;

import java.util.List;

import com.spring.rubrica.rubrica.dto.ContattoDTO;
import com.spring.rubrica.rubrica.dto.RubricaDTO;

public interface RubricaService {

    // solo dto nella service
    public void salva(RubricaDTO rubricaDTO);

    public RubricaDTO cercaPerID(int idRubrica);

    public List<RubricaDTO> visualizzaTutte();

    // quando aggiungi una rubrica serve l'id della stessa
    public RubricaDTO carica(int idRubrica, ContattoDTO contattoDTO);

    public ContattoDTO cercaContattoPerId(int idRubrica, int idContatto);

    public ContattoDTO modificaNumeroTelefono(int idRubrica, int idContatto, String numeroTelefono);

    public ContattoDTO eliminaContatto(int idRubrica, int idContatto);
}
