package com.test.finale.repository;

import java.util.HashMap;

import org.springframework.stereotype.Repository;

import com.test.finale.entities.Destinazione;
import com.test.finale.exceptions.classes.NotFoundException;
import com.test.finale.repository.interfaces.DaoDestinazione;

@Repository
public class DaoDestinazioneImpl implements DaoDestinazione {

    private HashMap<Long, Destinazione> mappaDestinazioni = new HashMap<>();

    public DaoDestinazioneImpl() {
        mappaDestinazioni.put(1L, new Destinazione("Roma"));
        mappaDestinazioni.put(2L, new Destinazione("Firenze"));
        mappaDestinazioni.put(3L, new Destinazione("Bologna"));
    }

    /*
    @Override
    public List<Destinazione> selectAll() {
        return new ArrayList<>(mappaDestinazioni.values());
    }
    */

    @Override
    public Destinazione selectById(Long idDestinazione) {
        Destinazione trovata = mappaDestinazioni.get(idDestinazione);

        if (trovata == null) {
            throw new NotFoundException("Destinazione con id " + idDestinazione + " non trovata.");
        }

        return trovata;
    }
}
