package com.ristorante.prova.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ristorante.prova.entities.Tavolo;

@Repository
public class TavoloDaoImpl implements TavoloDao{

    private int contId = 1;

    Map<Integer, Tavolo> dao = new HashMap<>();

    public TavoloDaoImpl() {
        Tavolo tavolo1 = new Tavolo("Sala 1", 4);
        Tavolo tavolo2 = new Tavolo("Sala 2", 2);
        Tavolo tavolo3 = new Tavolo("Terrazza", 6);

        tavolo1.setId(contId++);
        tavolo2.setId(contId++);
        tavolo3.setId(contId++);

        dao.put(tavolo1.getId(), tavolo1);
        dao.put(tavolo2.getId(), tavolo2);
        dao.put(tavolo3.getId(), tavolo3);
    }

    @Override
    public Tavolo selectById(int idTavolo) {
        if (!dao.containsKey(idTavolo)) {
            throw new RuntimeException("Id non trovato");
        }

        return dao.get(idTavolo);
    }
    

}
