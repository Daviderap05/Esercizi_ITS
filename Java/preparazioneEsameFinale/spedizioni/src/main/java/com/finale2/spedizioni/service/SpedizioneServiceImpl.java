package com.finale2.spedizioni.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finale2.spedizioni.dao.interfaces.DestinazioneDao;
import com.finale2.spedizioni.dao.interfaces.SpedizioneDao;
import com.finale2.spedizioni.dto.ColloDto;
import com.finale2.spedizioni.dto.SpedizioneDto;
import com.finale2.spedizioni.entities.Collo;
import com.finale2.spedizioni.entities.Destinazione;
import com.finale2.spedizioni.entities.Spedizione;
import com.finale2.spedizioni.enums.Stato;
import com.finale2.spedizioni.exceptions.classes.ConflictException;
import com.finale2.spedizioni.mapper.ColloMapper;
import com.finale2.spedizioni.mapper.SpedizioneMapper;
import com.finale2.spedizioni.service.interfaces.SpedizioneService;

@Service
public class SpedizioneServiceImpl implements SpedizioneService {

    @Autowired
    private DestinazioneDao daoDest;

    @Autowired
    private SpedizioneDao daoSped;

    @Override
    public SpedizioneDto addCollo(int idSped, ColloDto colloDto) {
        Spedizione sped = daoSped.selectById(idSped);

        if (sped.getStato() == Stato.CHIUSA) {
            throw new ConflictException("La spedizione risulta chiusa");
        }

        Collo collo = ColloMapper.toEntity(colloDto);
        collo.setId(daoSped.nextIdCollo());

        sped.getColli().add(collo);

        return SpedizioneMapper.toDto(sped);
    }

    @Override
    public SpedizioneDto close(int idSped) {
        Spedizione sped = daoSped.selectById(idSped);

        if (sped.getColli().isEmpty()) {
            throw new ConflictException("La spedione non ha colli");
        }

        sped.setStato(Stato.CHIUSA);

        return SpedizioneMapper.toDto(sped);
    }

    @Override
    public SpedizioneDto delete(int idSped) {
        if (daoSped.selectById(idSped).getStato() == Stato.CHIUSA) {
            throw new ConflictException("La spedizione risulta chiusa");
        }

        return SpedizioneMapper.toDto(daoSped.delete(idSped));
    }

    @Override
    public List<SpedizioneDto> elenco(Stato stato) {
        return daoSped.selectAll()
                .stream()
                .filter(s -> stato == null || s.getStato() == stato)
                .map(SpedizioneMapper::toDto)
                .sorted(Comparator.comparingInt(SpedizioneDto::getId))
                .toList();
    }

    @Override
    public SpedizioneDto open(int idDest) {
        Destinazione dest = daoDest.selectById(idDest);

        Spedizione sped = new Spedizione(dest, new ArrayList<>());
        SpedizioneDto spedDto = SpedizioneMapper.toDto(daoSped.create(sped));

        return spedDto;
    }

    @Override
    public Map<String, Integer> riepilogoSingolo(int idSped) {
        Spedizione sped = daoSped.selectById(idSped);

        return Map.of(
                "Id", idSped,
                "NumColli", sped.getColli().size(),
                "Peso", sped.getColli()
                        .stream()
                        .mapToInt(collo -> collo.getPeso())
                        .sum());
    }
}
