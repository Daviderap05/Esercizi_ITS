package com.finale2.spedizioni.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.finale2.spedizioni.dao.interfaces.DestinazioneDao;
import com.finale2.spedizioni.dto.DestinazioneDto;
import com.finale2.spedizioni.entities.Destinazione;
import com.finale2.spedizioni.exceptions.classes.NotFoundException;
import com.finale2.spedizioni.mapper.DestinazioneMapper;

@Repository
public class DestinazioneDaoImpl implements DestinazioneDao {

    private HashMap<Integer, Destinazione> daoDest = new HashMap<>();

    private int idCont = 1;

    public DestinazioneDaoImpl() {
        Destinazione dest1 = new Destinazione("Roma");
        Destinazione dest2 = new Destinazione("Firenze");
        Destinazione dest3 = new Destinazione("Bologna");

        dest1.setId(idCont++);
        dest2.setId(idCont++);
        dest3.setId(idCont++);

        daoDest.put(dest1.getId(), dest1);
        daoDest.put(dest2.getId(), dest2);
        daoDest.put(dest3.getId(), dest3);
    }

    @Override
    public Destinazione create(DestinazioneDto dest) {
        Destinazione destEntity = DestinazioneMapper.toEntity(dest);
        destEntity.setId(idCont++);

        daoDest.put(destEntity.getId(), destEntity);

        return destEntity;
    }

    @Override
    public Destinazione delete(int id) {
        if (!daoDest.containsKey(id)) {
            throw new NotFoundException("Destinazione non trovata");
        }

        return daoDest.remove(id);
    }

    @Override
    public List<Destinazione> selectAll() {
        return new ArrayList<Destinazione>(daoDest.values());
    }

    @Override
    public Destinazione selectById(int id) {
        if (!daoDest.containsKey(id)) {
            throw new NotFoundException("Destinazione non trovata");
        }

        return daoDest.get(id);
    }
}
