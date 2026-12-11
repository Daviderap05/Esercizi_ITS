package com.test.finale.mapper;ù

import com.test.finale.dto.SpedizioneDto;
import com.test.finale.entities.Spedizione;

public class MapperSpedizione {
    public static Spedizione daSpedizioneDtoASpedizione(SpedizioneDto spedizioneDto) {
        //List<ColloDto> listaColliDto = spedizioneDto.getColliDto();

        return new Spedizione(MapperDestinatari.daDestinazioneDtoADestinazione(spedizioneDto.getDestinazioneDto()),
                spedizioneDto.getColliDto().stream().map(MapperColli::daColliDtoAColli).toList());
    }
}
