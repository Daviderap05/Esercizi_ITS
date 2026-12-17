package com.ristorante.prova.service;

import java.util.List;
import java.util.Map;

import com.ristorante.prova.dto.ComandaDto;
import com.ristorante.prova.dto.PiattoDto;
import com.ristorante.prova.enums.Stato;

public interface ComandaService {
    public ComandaDto open(int idTavolo, int numeroCoperti);

    public ComandaDto addPiatto(int idComanda, PiattoDto piatto);

    public Map<String, Integer> conto(int idComanda);

    public ComandaDto close(int idComanda);

    public void delete(int idComanda);

    public List<Map<String, Object>> elenco(Stato stato, Integer idTavolo);
}
