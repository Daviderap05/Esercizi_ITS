package com.spedizioni2.spedizioni2.controller;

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

import com.spedizioni2.spedizioni2.dto.ColloDto;
import com.spedizioni2.spedizioni2.dto.SpedizioneDto;
import com.spedizioni2.spedizioni2.enums.Stato;
import com.spedizioni2.spedizioni2.service.interfaces.ServiceSped;

@RestController
@RequestMapping(path = "/spedizioni")
public class ControllerSped {

    @Autowired
    private ServiceSped service;

    @PostMapping
    public SpedizioneDto open(@RequestBody int idDest) {
        return service.open(idDest);
    }

    @PostMapping(path = "/{idSped}/colli")
    public SpedizioneDto addCollo(@PathVariable int idSped, @RequestBody ColloDto collo) {
        return service.addCollo(idSped, collo);
    }

    @GetMapping(path = "/{idSped}/riepilogo")
    public Map<String, Integer> riepilogo(@PathVariable int idSped) {
        return service.riepilogo(idSped);
    }

    @PatchMapping(path = "/{idSped}")
    public SpedizioneDto close(@PathVariable int idSped) {
        return service.close(idSped);
    }

    @DeleteMapping(path = "/{idSped}")
    public void deleteSped(@PathVariable int idSped) {
        service.deleteSped(idSped);
    }

    @GetMapping
    public List<SpedizioneDto> elencoSped(@RequestParam(required = false) Stato stato) {
        return service.elencoSped(stato);
    }
}
