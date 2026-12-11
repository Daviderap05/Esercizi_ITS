package com.test.finale.service.interfaces;

import java.util.List;
import java.util.Map;

import com.test.finale.dto.ColloDto;
import com.test.finale.dto.SpedizioneDto;
import com.test.finale.enums.Stato;

public interface SpedizioneService {

    public SpedizioneDto open(Long idDestinazione);

    public SpedizioneDto addCollo(Long idSpedizione, ColloDto colloDto);

    public Map<String, Long> recapSpedizione(Long idSpedizione);

    public SpedizioneDto close(Long idSpedizione);

    public SpedizioneDto deleteSpedizione(Long idSpedizione);

    public List<SpedizioneDto> selectSpedizioniConStato(Stato stato);
}
