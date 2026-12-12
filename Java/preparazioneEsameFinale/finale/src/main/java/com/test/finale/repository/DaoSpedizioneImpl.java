package com.test.finale.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.test.finale.entities.Spedizione;
import com.test.finale.exceptions.classes.NotFoundException;
import com.test.finale.repository.interfaces.DaoSpedizione;

@Repository
public class DaoSpedizioneImpl implements DaoSpedizione {

    private HashMap<Long, Spedizione> mappaSpedizione = new HashMap<>();

    // Gli Id meglio metterli nel Dao. static non serve
    private Long contIdSpedizioni = 1L;
    private Long contIdColli = 1L;

    @Override
    public Spedizione create(Spedizione spedizione) {
        /*
         * Il controllo diventa inutile se gli Id vengono gestiti qui
         * if (mappaSpedizione.containsKey(spedizione.getId())) {
         * throw new ConflictException("Spedizione già presente");
         * }
        */

        spedizione.setId(contIdSpedizioni++);
        mappaSpedizione.put(spedizione.getId(), spedizione);

        return spedizione;
    }

    @Override
    public Spedizione delete(Long idSpedizione) {
        Spedizione trovata = mappaSpedizione.get(idSpedizione);

        if (trovata == null) {
            throw new NotFoundException("Spedizione non presente");
        }

        return mappaSpedizione.remove(idSpedizione);
    }

    @Override
    public List<Spedizione> selectAll() {
        return new ArrayList<Spedizione>(mappaSpedizione.values());
    }

    @Override
    public Spedizione selectById(Long idSpedizione) {
        Spedizione trovata = mappaSpedizione.get(idSpedizione);

        if (trovata == null) {
            throw new NotFoundException("Spedizione non presente");
        }

        return trovata;
    }

    // il metodo serve per incrementare nella service gli id da mettere nei colli passati
    @Override
    public Long nextIdCollo() {
        return contIdColli++;
    }
}
