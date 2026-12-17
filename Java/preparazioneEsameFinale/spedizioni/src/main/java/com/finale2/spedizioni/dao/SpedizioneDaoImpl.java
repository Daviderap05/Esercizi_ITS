package com.finale2.spedizioni.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.finale2.spedizioni.dao.interfaces.SpedizioneDao;
import com.finale2.spedizioni.entities.Spedizione;
import com.finale2.spedizioni.exceptions.classes.NotFoundException;

@Repository
public class SpedizioneDaoImpl implements SpedizioneDao {

    public HashMap<Integer, Spedizione> daoSped = new HashMap<>();

    private int idContSped = 1;
    private int idContColli = 1;

    @Override
    public Spedizione create(Spedizione entity) {
        entity.setId(idContSped++);
        daoSped.put(entity.getId(), entity);

        return entity;
    }

    @Override
    public Spedizione delete(int id) {
        if (!daoSped.containsKey(id)) {
            throw new NotFoundException("Id non trovato");
        }

        return daoSped.remove(id);
    }

    @Override
    public int nextIdCollo() {
        return idContColli++;
    }

    @Override
    public List<Spedizione> selectAll() {
        return new ArrayList<Spedizione>(daoSped.values());
    }

    @Override
    public Spedizione selectById(int id) {
        if (!daoSped.containsKey(id)) {
            throw new NotFoundException("Id non trovato");
        }

        return daoSped.get(id);
    }
}
