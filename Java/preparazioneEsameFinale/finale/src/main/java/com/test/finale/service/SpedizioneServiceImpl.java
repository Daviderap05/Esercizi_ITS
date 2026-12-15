package com.test.finale.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.finale.dto.ColloDto;
import com.test.finale.dto.SpedizioneDto;
import com.test.finale.entities.Collo;
import com.test.finale.entities.Destinazione;
import com.test.finale.entities.Spedizione;
import com.test.finale.enums.Stato;
import com.test.finale.exceptions.classes.BadRequestException;
import com.test.finale.exceptions.classes.ConflictException;
import com.test.finale.mapper.MapperCollo;
import com.test.finale.mapper.MapperSpedizione;
import com.test.finale.repository.interfaces.DaoDestinazione;
import com.test.finale.repository.interfaces.DaoSpedizione;
import com.test.finale.service.interfaces.SpedizioneService;

@Service
public class SpedizioneServiceImpl implements SpedizioneService {

    @Autowired
    private DaoSpedizione daoSped;

    @Autowired
    private DaoDestinazione daoDest;

    @Override
    public SpedizioneDto addCollo(Long idSpedizione, ColloDto colloDto) {

        Spedizione spedizione = daoSped.selectById(idSpedizione);

        if (spedizione.getStato() == Stato.CHIUSA) {
            throw new ConflictException("La spedizione risulta chiusa");
        }

        if (colloDto.getPeso() <= 0) { // è opzionale alla creazione del collo il check viene già fatto
            throw new BadRequestException("Il peso è negativo o uguale a 0");
        }
        
        // Passaggio aggiuntivo per aggiungere l'id al collo che passiamo/creiamo
        Collo collo = MapperCollo.toEntity(colloDto);
        collo.setId(daoSped.nextIdCollo());

        spedizione.getColli().add(collo);

        return MapperSpedizione.toDto(spedizione);
    }

    @Override
    public SpedizioneDto close(Long idSpedizione) {
        Spedizione spedizione = daoSped.selectById(idSpedizione);

        if (spedizione.getColli().size() < 1) {     // valido anche .getColli().isEmpty()
            throw new ConflictException("La spedizione non contiene colli");
        }

        /*
         * if (spedizione.getStato() == Stato.CHIUSA) { è inutile se è già chiusa
         * evitiamo il doppio return
         * return MapperSpedizione.toDto(spedizione);
         * }
        */

        spedizione.setStato(Stato.CHIUSA);
        return MapperSpedizione.toDto(spedizione);
    }

    @Override
    public SpedizioneDto deleteSpedizione(Long idSpedizione) {
        Spedizione spedizione = daoSped.selectById(idSpedizione);

        if (spedizione.getStato() == Stato.CHIUSA) {
            throw new ConflictException("La spedizione è già conclusa");
        }

        daoSped.delete(idSpedizione);
        return MapperSpedizione.toDto(spedizione);
    }

    @Override
    public SpedizioneDto open(Long idDestinazione) {

        Destinazione destinazione = daoDest.selectById(idDestinazione);

        Spedizione spedizione = new Spedizione(destinazione, new ArrayList<>());
        SpedizioneDto spedizioneDto = MapperSpedizione.toDto(daoSped.create(spedizione));

        // spostato per la gestione degli id
        // se lo crea il dao l'id della spedizione, per evitare che il dto abbia 
        // id null prima si mette nel dao e poi si crea il dto da restituire

        // daoSped.create(spedizione);

        return spedizioneDto;
    }

    @Override
    public Map<String, Long> recapSpedizione(Long idSpedizione) {
        Spedizione spedizione = daoSped.selectById(idSpedizione);

        // Il controllo è opzionale visto che il return gestisce già la lista vuota
        // Il motivo è che size() e sum() danno già 0

        /*
         * if (spedizione.getColli().isEmpty()) {
         * return new HashMap<>(Map.of("Id_Spedizione", idSpedizione, "Num_Colli", 0L,
         * "Peso", 0L));
         * }
        */

        return new HashMap<>(Map.of( // si può scrivere anche direttamente "return Map.of (...)" lasciandola
                                     // immutabile (nessuno la modifica)
                "Id_Spedizione", idSpedizione,
                "Num_Colli", (long) spedizione.getColli().size(),
                "Peso", spedizione.getColli().stream().mapToLong(collo -> collo.getPeso()).sum())

        // "mapToLong" ci evita la conversione e ci permette di usare .sum() che
        // funziona solo sui primitivi
        // Per stringere ancora si può scrivere .mapToLong(Collo::getPeso) aggiungendo
        // il giusto import
        );
    }

    @Override
    public List<SpedizioneDto> selectSpedizioniConStato(Stato stato) {
        // List<Spedizione> spedizioni = daoSped.selectAll();

        return daoSped.selectAll().stream()
                .filter(s -> stato == null || s.getStato() == stato)    // prende anche null perché altrimenti non lascerebbe passare nessuna spedizione
                .sorted(Comparator.comparing(Spedizione::getId))
                .map(MapperSpedizione::toDto)
                .toList();
    }
}
