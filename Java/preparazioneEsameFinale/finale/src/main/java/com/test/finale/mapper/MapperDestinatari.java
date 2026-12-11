package com.test.finale.mapper;

import com.test.finale.dto.DestinazioneDto;
import com.test.finale.entities.Destinazione;

public class MapperDestinatari {
    public static Destinazione daDestinazioneDtoADestinazione(DestinazioneDto destinazioneDto) {
        return new Destinazione(destinazioneDto.getCitta());
    }
    
    public static DestinazioneDto daDestinazioneADestinazioneDto (Destinazione destinazione){
        DestinazioneDto destinazioneDto = new DestinazioneDto();
        destinazioneDto.setCitta(destinazione.getCitta());

        return destinazioneDto;
    }
}
