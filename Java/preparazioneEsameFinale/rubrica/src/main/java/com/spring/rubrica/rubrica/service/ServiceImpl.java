package com.spring.rubrica.rubrica.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.rubrica.rubrica.dao.DAORubrica;
import com.spring.rubrica.rubrica.dto.ContattoDTO;
import com.spring.rubrica.rubrica.dto.RubricaDTO;
import com.spring.rubrica.rubrica.entity.Contatto;
import com.spring.rubrica.rubrica.entity.Rubrica;
import com.spring.rubrica.rubrica.mapper.Mapper;

@Service    // obbligatorio nella service per poterla iniettare nella controller
public class ServiceImpl implements RubricaService{

    // per lavorare serve il dao che bisogna iniettare
    @Autowired
    private DAORubrica dao;

    @Override
    public RubricaDTO carica(int idRubrica, ContattoDTO contattoDTO) {
        // si cerca la rubrica per id
        Rubrica rubrica = dao.selectById(idRubrica);

        //inserisco il contatto
        rubrica.getListaContatti().add(Mapper.daContattoDTOAContatto(contattoDTO));

        // trasformo
        return Mapper.daRubricaARubricaDTO(rubrica);
    }

    @Override
    public RubricaDTO cercaPerID(int idRubrica) {
        // chiamiamo il dao
        Rubrica rubrica = dao.selectById(idRubrica);

        // trasformazione
        return Mapper.daRubricaARubricaDTO(rubrica);


    }

    @Override
    public void salva(RubricaDTO rubricaDTO) {
        //trasformazione
        Rubrica rubrica = Mapper.daRubricaDTOARubrica(rubricaDTO);

        //chiamata al DAO
        dao.insert(rubrica);
    }

    @Override
    public List<RubricaDTO> visualizzaTutte() {
        List<Rubrica> listaRubriche = dao.selectAll();

        return listaRubriche.stream().map(Mapper::daRubricaARubricaDTO).toList();
    }

    @Override
    public ContattoDTO cercaContattoPerId(int idRubrica, int idContatto) {
        Rubrica rubrica = dao.selectById(idRubrica);

        Contatto contatto = rubrica.getListaContatti().stream().filter(c -> c.getId() == idContatto).findFirst()
                .orElseThrow(() -> new RuntimeException("Errore"));
        
       return Mapper.daContattoAContattoDTO(contatto);
    }

    @Override
    public ContattoDTO eliminaContatto(int idRubrica, int idContatto) {
        Rubrica rubrica = dao.selectById(idRubrica);

        Contatto contatto = rubrica.getListaContatti().stream().filter(c -> c.getId() == idContatto).findFirst()
                .orElseThrow(() -> new RuntimeException("Errore, contatto con id: " + idContatto + " non è presente."));
        
        rubrica.getListaContatti().remove(contatto);
        return Mapper.daContattoAContattoDTO(contatto);

    }

    @Override
    public ContattoDTO modificaNumeroTelefono(int idRubrica, int idContatto, String numeroTelefono) {
        Rubrica rubrica = dao.selectById(idRubrica);

        Contatto contatto = rubrica.getListaContatti().stream().filter(c -> c.getId() == idContatto).findFirst()
                .orElseThrow(() -> new RuntimeException("Errore, contatto con id: " + idContatto + " non è presente."));

        contatto.setNumero(numeroTelefono);
        return Mapper.daContattoAContattoDTO(contatto);
    }
}
