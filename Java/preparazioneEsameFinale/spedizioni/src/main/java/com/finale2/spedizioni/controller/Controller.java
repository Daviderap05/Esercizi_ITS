package com.finale2.spedizioni.controller;

import org.springframework.web.bind.annotation.RestController;

import com.finale2.spedizioni.dto.ColloDto;
import com.finale2.spedizioni.dto.SpedizioneDto;
import com.finale2.spedizioni.enums.Stato;
import com.finale2.spedizioni.service.interfaces.SpedizioneService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(path = "/spedizioni")
public class Controller {

    @Autowired
    private SpedizioneService service;

    @PostMapping
    public SpedizioneDto open(@RequestBody int idDest) {
        return service.open(idDest);
    }

    @PatchMapping(path = "/{idSped}")
    public SpedizioneDto close(@PathVariable int idSped) {
        return service.close(idSped);
    }

    @PostMapping(path = "/{idSped}/colli")
    public SpedizioneDto addCollo(@PathVariable int idSped, @RequestBody ColloDto colloDto) {
        return service.addCollo(idSped, colloDto);
    }

    @GetMapping(path = "/{idSped}/riepilogo")
    public Map<String, Integer> riepilogoSingolo(@PathVariable int idSped) {
        return service.riepilogoSingolo(idSped);
    }

    @DeleteMapping(path = "/{idSped}")
    public SpedizioneDto delete(@PathVariable int idSped) {
        return service.delete(idSped);
    }

    @GetMapping
    public List<SpedizioneDto> elenco(@RequestParam(required = false) Stato stato) {
        return service.elenco(stato);
    }
}
