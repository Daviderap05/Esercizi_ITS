package com.finale2.spedizioni.service.interfaces;

import java.util.List;
import java.util.Map;

import com.finale2.spedizioni.dto.ColloDto;
import com.finale2.spedizioni.dto.SpedizioneDto;
import com.finale2.spedizioni.enums.Stato;

public interface SpedizioneService {
    public SpedizioneDto open(int idDest);

    public SpedizioneDto close(int idSped);

    public SpedizioneDto addCollo(int idSped, ColloDto colloDto);

    public Map<String, Integer> riepilogoSingolo(int idSped);

    public SpedizioneDto delete(int idSped);

    public List<SpedizioneDto> elenco(Stato stato);
}
