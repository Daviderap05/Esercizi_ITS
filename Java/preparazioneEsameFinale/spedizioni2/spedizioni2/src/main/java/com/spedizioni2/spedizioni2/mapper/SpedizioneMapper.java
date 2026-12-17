package com.spedizioni2.spedizioni2.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import com.spedizioni2.spedizioni2.dto.SpedizioneDto;
import com.spedizioni2.spedizioni2.entities.Spedizione;

public class SpedizioneMapper {
    public static Spedizione toEntity(SpedizioneDto dto) {
        return new Spedizione(DestinazioneMapper.toEntity(dto.getDest()),
                dto.getColli()
                        .stream()
                        .map(ColloMapper::toEntity)
                        .collect(Collectors.toCollection(ArrayList::new)));
    }

    public static SpedizioneDto toDto(Spedizione entity) {
        SpedizioneDto dto = new SpedizioneDto(DestinazioneMapper.toDto(entity.getDest()),
                entity.getColli()
                        .stream()
                        .map(ColloMapper::toDto)
                        .collect(Collectors.toCollection(ArrayList::new)));

        dto.setId(entity.getId());

        return dto;
    }
}
