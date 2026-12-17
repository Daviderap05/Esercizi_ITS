package com.ristorante.prova.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ristorante.prova.dao.ComandaDao;
import com.ristorante.prova.dao.TavoloDao;
import com.ristorante.prova.dto.ComandaDto;
import com.ristorante.prova.dto.PiattoDto;
import com.ristorante.prova.entities.Comanda;
import com.ristorante.prova.entities.Piatto;
import com.ristorante.prova.entities.Tavolo;
import com.ristorante.prova.enums.Stato;
import com.ristorante.prova.mapper.ComandaMapper;
import com.ristorante.prova.mapper.PiattoMapper;

@Service
public class ComandaServiceImpl implements ComandaService {

    @Autowired
    private ComandaDao daoComanda;

    @Autowired
    private TavoloDao daoTavolo;

    @Override
    public ComandaDto open(int idTavolo, int numeroCoperti) {
        Tavolo tavolo = daoTavolo.selectById(idTavolo);

        if (daoComanda.selectAll().stream()
                .anyMatch(c -> c.getTavolo().getId() == idTavolo && c.getStato() == Stato.APERTA)) {
            throw new RuntimeException("Il tavolo ha una comanda già aperta");
        }

        if (numeroCoperti > tavolo.getPosti()) {
            throw new RuntimeException("Comanda per troppe persone del tavolo");
        }

        Comanda comanda = new Comanda(tavolo, new ArrayList<>(), numeroCoperti);

        daoComanda.insert(comanda);

        return ComandaMapper.toDto(comanda);
    }

    @Override
    public ComandaDto addPiatto(int idComanda, PiattoDto piatto) {
        Piatto piattoEntity = PiattoMapper.toEntity(piatto);
        Comanda comanda = daoComanda.selectById(idComanda);

        if (comanda.getStato() == Stato.CHIUSA) {
            throw new RuntimeException("La comanda risulta chiusa");
        }

        piattoEntity.setId(daoComanda.NextIdPiatto());
        comanda.getPiatti().add(piattoEntity);

        return ComandaMapper.toDto(comanda);
    }

    @Override
    public Map<String, Integer> conto(int idComanda) {
        Comanda comanda = daoComanda.selectById(idComanda);

        int quantita = comanda.getPiatti()
                .stream()
                .mapToInt(c -> c.getQuantita())
                .sum();

        int conto = comanda.getPiatti()
                .stream()
                .mapToInt(c -> c.getPrezzoCentesimi() * c.getQuantita())
                .sum();

        float media = (float) conto / comanda.getCoperti();

        return Map.of(
                "Numero_portate", quantita,
                "Totale_centesimi", conto,
                "Spesa_media", Math.round(media));
    }

    @Override
    public ComandaDto close(int idComanda) {
        Comanda comanda = daoComanda.selectById(idComanda);

        if (comanda.getPiatti().isEmpty()) {
            throw new RuntimeException("La comanda non ha piatti");
        }

        comanda.setStato(Stato.CHIUSA);
        return ComandaMapper.toDto(comanda);
    }

    @Override
    public void delete(int idComanda) {
        daoComanda.delete(idComanda);
    }

    @Override
    public List<Map<String, Object>> elenco(Stato stato, Integer idTavolo) {
        return daoComanda.selectAll().stream()
                .filter(c -> (stato == null || c.getStato() == stato)
                        && (idTavolo == null || c.getTavolo().getId() == idTavolo))
                .sorted(Comparator.comparingInt(Comanda::getId))
                .<Map<String, Object>>map(c -> Map.of(
                        "id", c.getId(),
                        "tavolo", c.getTavolo().getDenom(),
                        "coperti", c.getCoperti(),
                        "stato", c.getStato()))
                .collect(Collectors.toCollection(ArrayList::new));
    }

}
