package com.test.finale.repository;

import java.util.HashMap;

import org.springframework.stereotype.Repository;

import com.test.finale.entities.Destinazione;
import com.test.finale.exceptions.classes.NotFoundException;
import com.test.finale.repository.interfaces.DaoDestinazione;

@Repository
public class DaoDestinazioneImpl implements DaoDestinazione {

    private HashMap<Long, Destinazione> mappaDestinazioni = new HashMap<>();

    // Gli Id meglio metterli nel Dao. static non serve
    private Long contIdDestinazioni = 1L;

    public DaoDestinazioneImpl() {

        Destinazione dest1 = new Destinazione("Roma");
        dest1.setId(contIdDestinazioni++);

        Destinazione dest2 = new Destinazione("Firenze");
        dest2.setId(contIdDestinazioni++);

        Destinazione dest3 = new Destinazione("Bologna");
        dest3.setId(contIdDestinazioni++);

        mappaDestinazioni.put(dest1.getId(), dest1);
        mappaDestinazioni.put(dest2.getId(), dest2);
        mappaDestinazioni.put(dest3.getId(), dest3);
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
