package com.finale2.spedizioni.mapper;

import com.finale2.spedizioni.dto.DestinazioneDto;
import com.finale2.spedizioni.entities.Destinazione;

public class DestinazioneMapper {
    public static DestinazioneDto toDto(Destinazione entity) {
        DestinazioneDto dto = new DestinazioneDto();

        dto.setId(entity.getId());
        dto.setCittà(entity.getCittà());

        return dto;
    }

    public static Destinazione toEntity(DestinazioneDto dto) {
        return new Destinazione(dto.getCittà());
    }
}
