package com.test.finale.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.finale.dto.ColloDto;
import com.test.finale.dto.SpedizioneDto;
import com.test.finale.enums.Stato;
import com.test.finale.exceptions.classes.BadRequestException;
import com.test.finale.service.interfaces.SpedizioneService;

@RestController
@RequestMapping(path = "/spedizioni")
public class ControllerSped {

    @Autowired
    private SpedizioneService service;

    // per creare i metodi più veloemente tasto destri -> azione origine -> Generate Delegate Methods

    @PostMapping
    public SpedizioneDto open(@RequestBody Long idDestinazione) {
        return service.open(idDestinazione);
    }

    @PostMapping(path = "/{idSpedizione}/colli")
    public SpedizioneDto addCollo(@PathVariable Long idSpedizione, @RequestBody ColloDto colloDto) {
        return service.addCollo(idSpedizione, colloDto);
    }

    @GetMapping(path = "/{idSpedizione}/riepilogo")
    public Map<String, Long> recapSpedizione(@PathVariable Long idSpedizione) {
        return service.recapSpedizione(idSpedizione);
    }

    @PatchMapping(path = "/{idSpedizione}")
    public SpedizioneDto close(@PathVariable Long idSpedizione, @RequestParam Stato stato) {    // lo stato e il check si può mettere anche nel Service
        if (stato != Stato.CHIUSA) {
            throw new BadRequestException("Stato non valido: è ammesso solo CHIUSA");
        }
    
        return service.close(idSpedizione);
    }

    @DeleteMapping(path = "/{idSpedizione}")
    public SpedizioneDto deleteSpedizione(@PathVariable Long idSpedizione) {
        return service.deleteSpedizione(idSpedizione);
    }

    // RequestParam rende il parametro obbligatorio di deafult quindi bisogna mettere (required = false)

    @GetMapping
    public List<SpedizioneDto> selectSpedizioniConStato(@RequestParam(required = false) Stato stato) {
        return service.selectSpedizioniConStato(stato);
    }
}
