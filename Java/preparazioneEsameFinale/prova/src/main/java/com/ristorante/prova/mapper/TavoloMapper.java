package com.ristorante.prova.mapper;

import com.ristorante.prova.dto.TavoloDto;
import com.ristorante.prova.entities.Tavolo;

public class TavoloMapper {
    public static Tavolo toEntity(TavoloDto dto) {
        return new Tavolo(dto.getDenom(), dto.getPosti());
    }

    public static TavoloDto toDto(Tavolo entity) {
        TavoloDto dto = new TavoloDto(entity.getDenom(), entity.getPosti());
        dto.setId(entity.getId());

        return dto;
    }
}
