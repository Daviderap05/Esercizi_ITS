package com.finale2.spedizioni.mapper;

import com.finale2.spedizioni.dto.ColloDto;
import com.finale2.spedizioni.entities.Collo;

public class ColloMapper {
    public static ColloDto toDto(Collo entity) {
        ColloDto dto = new ColloDto();

        dto.setId(entity.getId());
        dto.setDescr(entity.getDescr());
        dto.setPeso(entity.getPeso());

        return dto;
    }
    
    public static Collo toEntity(ColloDto dto){
        return new Collo(dto.getDescr(), dto.getPeso());
    }
}
