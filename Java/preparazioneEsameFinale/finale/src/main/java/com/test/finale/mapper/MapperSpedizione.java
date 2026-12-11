package com.test.finale.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import com.test.finale.dto.SpedizioneDto;
import com.test.finale.entities.Spedizione;

public class MapperSpedizione {
        public static Spedizione toEntity(SpedizioneDto spedizioneDto) {
                // List<ColloDto> listaColliDto = spedizioneDto.getColliDto();

                return new Spedizione(MapperDestinazione.toEntity(spedizioneDto.getDestinazioneDto()),
                                spedizioneDto.getColliDto().stream().map(MapperCollo::toEntity)
                                                .collect(Collectors.toCollection(ArrayList::new)));
        }

        public static SpedizioneDto toDto(Spedizione spedizione) {
                SpedizioneDto spedizioneDto = new SpedizioneDto();

                spedizioneDto.setId(spedizione.getId());

                spedizioneDto
                                .setDestinazioneDto(MapperDestinazione.toDto(spedizione.getDestinazione()));

                spedizioneDto.setColliDto(
                                spedizione.getColli().stream().map(MapperCollo::toDto)
                                                .collect(Collectors.toCollection(ArrayList::new)));

                spedizioneDto.setStato(spedizione.getStato());

                return spedizioneDto;
        }
}

// .collect(Collectors.toCollection(ArrayList::new)));
// Usare questo piuttosto che toList()permette di avere sempre delle liste mutabili.
// Consiglio: Impararlo a memoria per poterlo usare nell'esame. 
