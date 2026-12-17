package com.spedizioni2.spedizioni2.mapper;

import com.spedizioni2.spedizioni2.dto.ColloDto;
import com.spedizioni2.spedizioni2.entities.Collo;

public class ColloMapper {
    public static Collo toEntity(ColloDto dto) {
        return new Collo(dto.getDescr(), dto.getPeso());
    }

    public static ColloDto toDto(Collo entity) {
        ColloDto dto = new ColloDto(entity.getDescr(), entity.getPeso());

        dto.setId(entity.getId());

        return dto;
    }
}
