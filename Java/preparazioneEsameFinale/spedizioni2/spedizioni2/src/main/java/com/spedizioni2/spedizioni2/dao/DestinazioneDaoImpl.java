package com.spedizioni2.spedizioni2.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spedizioni2.spedizioni2.dao.interfaces.DestinazioneDao;
import com.spedizioni2.spedizioni2.entities.Destinazione;
import com.spedizioni2.spedizioni2.exceptions.classes.NotFoundException;

@Repository
public class DestinazioneDaoImpl implements DestinazioneDao{

    Map<Integer, Destinazione> mappa = new HashMap<>();

    private int idCont = 1;

    
    public DestinazioneDaoImpl() {
        Destinazione dest1 = new Destinazione("Roma");
        Destinazione dest2 = new Destinazione("Bologna");
        Destinazione dest3 = new Destinazione("Firenze");

        dest1.setId(idCont++);
        dest2.setId(idCont++);
        dest3.setId(idCont++);

        mappa.put(dest1.getId(), dest1);
        mappa.put(dest2.getId(), dest2);
        mappa.put(dest3.getId(), dest3);
    }


    @Override
    public Destinazione selectById(int idDest) {
        if (!mappa.containsKey(idDest)) {
            throw new NotFoundException("Id non trovato");
        }

        return mappa.get(idDest);
    }
}
