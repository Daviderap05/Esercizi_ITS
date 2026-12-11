package com.test.finale.mapper;

import com.test.finale.dto.SpedizioneDto;
import com.test.finale.entities.Spedizione;

public class MapperSpedizione {
    public static Spedizione daSpedizioneDtoASpedizione(SpedizioneDto spedizioneDto) {
        // List<ColloDto> listaColliDto = spedizioneDto.getColliDto();

        return new Spedizione(MapperDestinatari.daDestinazioneDtoADestinazione(spedizioneDto.getDestinazioneDto()),
                spedizioneDto.getColliDto().stream().map(MapperColli::daColliDtoAColli).toList());
    }

    public static SpedizioneDto daSpedizioneASpedizioneDto(Spedizione spedizione) {
        SpedizioneDto spedizioneDto = new SpedizioneDto();

        spedizioneDto
                .setDestinazioneDto(MapperDestinatari.daDestinazioneADestinazioneDto(spedizione.getDestinazione()));

        spedizioneDto.setColliDto(spedizione.getColli().stream().map(MapperColli::daColliAColliDto).toList());

        spedizioneDto.setStato(spedizione.getStato());

        return spedizioneDto;
    }
}
