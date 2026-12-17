package com.spedizioni2.spedizioni2.mapper;

import com.spedizioni2.spedizioni2.dto.DestinazioneDto;
import com.spedizioni2.spedizioni2.entities.Destinazione;

public class DestinazioneMapper {
    public static Destinazione toEntity(DestinazioneDto dto) {
        return new Destinazione(dto.getCitta());
    }

    public static DestinazioneDto toDto(Destinazione entity) {
        DestinazioneDto dto = new DestinazioneDto(entity.getCitta());

        dto.setId(entity.getId());

        return dto;
    }
}
