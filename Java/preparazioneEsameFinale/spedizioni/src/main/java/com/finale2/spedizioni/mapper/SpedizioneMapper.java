package com.finale2.spedizioni.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import com.finale2.spedizioni.dto.SpedizioneDto;
import com.finale2.spedizioni.entities.Spedizione;

public class SpedizioneMapper {
    public static SpedizioneDto toDto(Spedizione entity) {
        SpedizioneDto dto = new SpedizioneDto();

        dto.setId(entity.getId());
        dto.setStato(entity.getStato());
        dto.setDestinazione(DestinazioneMapper.toDto(entity.getDestinazione()));

        dto.setColli(entity.getColli()
                .stream()
                .map(ColloMapper::toDto)
                .collect(Collectors.toCollection(ArrayList::new)));

        return dto;
    }

    public static Spedizione toEntity(SpedizioneDto dto) {
        return new Spedizione(DestinazioneMapper.toEntity(dto.getDestinazione()),
                dto.getColli()
                        .stream()
                        .map(ColloMapper::toEntity)
                        .collect(Collectors.toCollection(ArrayList::new)));
    }
}
