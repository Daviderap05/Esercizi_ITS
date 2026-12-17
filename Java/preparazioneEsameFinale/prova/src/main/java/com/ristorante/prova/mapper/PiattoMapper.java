package com.ristorante.prova.mapper;

import com.ristorante.prova.dto.PiattoDto;
import com.ristorante.prova.entities.Piatto;

public class PiattoMapper {
    public static Piatto toEntity(PiattoDto dto) {
        return new Piatto(dto.getNome(), dto.getPrezzoCentesimi(), dto.getQuantita());
    }

    public static PiattoDto toDto(Piatto entity) {
        PiattoDto dto = new PiattoDto(entity.getNome(), entity.getPrezzoCentesimi(), entity.getQuantita());
        dto.setId(entity.getId());

        return dto;
    }
}
