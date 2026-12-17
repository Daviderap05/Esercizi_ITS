package com.ristorante.prova.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import com.ristorante.prova.dto.ComandaDto;
import com.ristorante.prova.entities.Comanda;

public class ComandaMapper {
    public static Comanda toEntity(ComandaDto dto) {
        return new Comanda(TavoloMapper.toEntity(dto.getTavolo()),
                dto.getPiatti().stream()
                        .map(PiattoMapper::toEntity)
                        .collect(Collectors.toCollection(ArrayList::new)),
                dto.getCoperti());
    }

    public static ComandaDto toDto(Comanda entity) {
        ComandaDto dto = new ComandaDto(TavoloMapper.toDto(entity.getTavolo()),
                entity.getPiatti().stream()
                        .map(PiattoMapper::toDto)
                        .collect(Collectors.toCollection(ArrayList::new)),
                entity.getCoperti());

        dto.setId(entity.getId());
        dto.setStato(entity.getStato());

        return dto;
    }
}
