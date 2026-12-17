package com.ristorante.prova.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ristorante.prova.entities.Comanda;

@Repository
public class ComandaDaoImpl implements ComandaDao{

    private int contIdComanda = 1;
    private int contIdPiatto = 1;

    Map<Integer, Comanda> dao = new HashMap<>();

    @Override
    public Comanda selectById(int idComanda) {
        if (!dao.containsKey(idComanda)) {
            throw new RuntimeException("Id non trovato");
        }

        return dao.get(idComanda);
    }

    @Override
    public List<Comanda> selectAll() {
        return dao.values().stream().toList();
    }

    @Override
    public void delete(int idComanda) {
        if (!dao.containsKey(idComanda)) {
            throw new RuntimeException("Id non trovato");
        }

        dao.remove(idComanda);
    }

    @Override
    public Comanda insert(Comanda comanda) {
        comanda.setId(contIdComanda++);

        dao.putIfAbsent(comanda.getId(), comanda);

        return comanda;
    }

    @Override
    public int NextIdPiatto() {
        return contIdPiatto++;
    }
}
