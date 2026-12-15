package com.test.finale.mapper;

import com.test.finale.dto.DestinazioneDto;
import com.test.finale.entities.Destinazione;

public class MapperDestinazione {
    public static Destinazione toEntity(DestinazioneDto destinazioneDto) {
        return new Destinazione(destinazioneDto.getCitta());
    }
    
    public static DestinazioneDto toDto(Destinazione destinazione) {
        DestinazioneDto destinazioneDto = new DestinazioneDto();

        destinazioneDto.setId(destinazione.getId());
        destinazioneDto.setCitta(destinazione.getCitta());

        return destinazioneDto;
    }
}