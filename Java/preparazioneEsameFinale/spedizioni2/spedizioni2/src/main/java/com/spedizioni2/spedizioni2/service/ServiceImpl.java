package com.spedizioni2.spedizioni2.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spedizioni2.spedizioni2.dao.interfaces.DestinazioneDao;
import com.spedizioni2.spedizioni2.dao.interfaces.SpedizioneDao;
import com.spedizioni2.spedizioni2.dto.ColloDto;
import com.spedizioni2.spedizioni2.dto.SpedizioneDto;
import com.spedizioni2.spedizioni2.entities.Collo;
import com.spedizioni2.spedizioni2.entities.Destinazione;
import com.spedizioni2.spedizioni2.entities.Spedizione;
import com.spedizioni2.spedizioni2.enums.Stato;
import com.spedizioni2.spedizioni2.exceptions.classes.ConflictException;
import com.spedizioni2.spedizioni2.mapper.ColloMapper;
import com.spedizioni2.spedizioni2.mapper.SpedizioneMapper;
import com.spedizioni2.spedizioni2.service.interfaces.ServiceSped;

@Service
public class ServiceImpl implements ServiceSped {

    @Autowired
    private DestinazioneDao daoDest;

    @Autowired
    private SpedizioneDao daoSped;

    @Override
    public SpedizioneDto open(int idDest) {
        Destinazione dest = daoDest.selectById(idDest);

        Spedizione sped = new Spedizione(dest);
        daoSped.insert(sped);

        return SpedizioneMapper.toDto(sped);
    }

    @Override
    public SpedizioneDto addCollo(int idSped, ColloDto collo) {
        Spedizione sped = daoSped.selectById(idSped);

        if (sped.getStato() == Stato.CHIUSA) {
            throw new ConflictException("La spedizione è già chiusa");
        }

        Collo colloEntity = ColloMapper.toEntity(collo);
        colloEntity.setId(daoSped.nextIdcollo());

        sped.getColli().add(colloEntity);

        return SpedizioneMapper.toDto(sped);
    }

    @Override
    public Map<String, Integer> riepilogo(int idSped) {
        Spedizione sped = daoSped.selectById(idSped);

        return Map.of(
                "Id", sped.getId(),
                "NumColli", sped.getColli().size(),
                "Peso", sped.getColli()
                        .stream()
                        .mapToInt(c -> c.getPeso())
                        .sum());
    }

    @Override
    public SpedizioneDto close(int idSped) {
        Spedizione sped = daoSped.selectById(idSped);

        if (sped.getColli().isEmpty()) {
            throw new ConflictException("Spedizione non ha colli");
        }

        sped.setStato(Stato.CHIUSA);

        return SpedizioneMapper.toDto(sped);
    }

    @Override
    public void deleteSped(int idSped) {

        if (daoSped.selectById(idSped).getStato() == Stato.CHIUSA) {
            throw new ConflictException("Spedizione già chiusa");
        }

        daoSped.delete(idSped);
    }

    @Override
    public List<SpedizioneDto> elencoSped(Stato stato) {
        return daoSped.selectAll()
                .stream()
                .filter(s -> s.getStato() == stato || stato == null)
                .sorted(Comparator.comparingInt(Spedizione::getId))
                .map(SpedizioneMapper::toDto)
                .toList();
    }
}
