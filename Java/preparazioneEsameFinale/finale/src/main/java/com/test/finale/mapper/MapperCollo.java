package com.test.finale.mapper;

import com.test.finale.dto.ColloDto;
import com.test.finale.entities.Collo;

public class MapperCollo {
    public static Collo toEntity(ColloDto colloDto) {
        return new Collo(colloDto.getDescrizione(), colloDto.getPeso());
    }

    public static ColloDto toDto(Collo collo) {
        ColloDto colloDto = new ColloDto();

        colloDto.setId(collo.getId());
        colloDto.setDescrizione(collo.getDescrizione());
        colloDto.setPeso(collo.getPeso());

        return colloDto;
    }
}
