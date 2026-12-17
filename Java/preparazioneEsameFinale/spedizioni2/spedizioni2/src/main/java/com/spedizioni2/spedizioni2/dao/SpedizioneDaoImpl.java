package com.spedizioni2.spedizioni2.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spedizioni2.spedizioni2.dao.interfaces.SpedizioneDao;
import com.spedizioni2.spedizioni2.entities.Spedizione;
import com.spedizioni2.spedizioni2.exceptions.classes.NotFoundException;

@Repository
public class SpedizioneDaoImpl implements SpedizioneDao{

    Map<Integer, Spedizione> mappa = new HashMap<>();

    private int idContSped = 1;
    private int idCollo = 1;

    @Override
    public Spedizione selectById(int idSped) {
        if (!mappa.containsKey(idSped)) {
            throw new NotFoundException("Id non trovato");
        }

        return mappa.get(idSped);
    }

    @Override
    public List<Spedizione> selectAll() {
        return mappa.values().stream().toList(); //.collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public Spedizione delete(int idSped) {
        if (!mappa.containsKey(idSped)) {
            throw new NotFoundException("Id non trovato");
        }

        return mappa.remove(idSped);
    }

    @Override
    public Spedizione insert(Spedizione spedizione) {
        spedizione.setId(idContSped++);

        mappa.putIfAbsent(spedizione.getId(), spedizione);

        return spedizione;
    }

    @Override
    public int nextIdcollo() {
        return idCollo++;
    }
}
