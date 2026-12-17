package com.spedizioni2.spedizioni2.service.interfaces;

import java.util.List;
import java.util.Map;

import com.spedizioni2.spedizioni2.dto.ColloDto;
import com.spedizioni2.spedizioni2.dto.SpedizioneDto;
import com.spedizioni2.spedizioni2.enums.Stato;

public interface ServiceSped {
    public SpedizioneDto open(int idDest);

    public SpedizioneDto addCollo(int idSped, ColloDto collo);

    public Map<String, Integer> riepilogo(int idSped);

    public SpedizioneDto close(int idSped);
    
    public void deleteSped(int idSped);

    public List<SpedizioneDto> elencoSped(Stato stato);
}
