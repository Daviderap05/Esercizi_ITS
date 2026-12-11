package com.test.finale.mapper;

import com.test.finale.dto.ColloDto;
import com.test.finale.entities.Collo;

public class MapperColli {
    public static Collo daColliDtoAColli(ColloDto colloDto) {
        return new Collo(colloDto.getDescrizione(), colloDto.getPeso());
    }

    public static ColloDto daColliAColliDto(Collo collo) {
        ColloDto colloDto = new ColloDto();

        colloDto.setDescrizione(collo.getDescrizione());
        colloDto.setPeso(collo.getPeso());

        return colloDto;
    }
}
