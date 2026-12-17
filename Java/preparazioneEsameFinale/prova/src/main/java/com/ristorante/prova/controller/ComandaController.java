package com.ristorante.prova.controller;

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

import com.ristorante.prova.dto.ComandaDto;
import com.ristorante.prova.dto.PiattoDto;
import com.ristorante.prova.enums.Stato;
import com.ristorante.prova.service.ComandaService;

@RestController
@RequestMapping(path = "/comande")
public class ComandaController {

    @Autowired
    private ComandaService service;

    @PostMapping
    public ComandaDto open(@RequestParam int idTavolo, @RequestParam int numeroCoperti) {
        return service.open(idTavolo, numeroCoperti);
    }

    @PostMapping(path = "/{idComanda}/piatti")
    public ComandaDto addPiatto(@PathVariable int idComanda, @RequestBody PiattoDto piatto) {
        return service.addPiatto(idComanda, piatto);
    }

    @GetMapping(path = "/{idComanda}/conto")
    public Map<String, Integer> conto(@PathVariable int idComanda) {
        return service.conto(idComanda);
    }

    @PatchMapping(path = "/{idComanda}")
    public ComandaDto close(@PathVariable int idComanda) {
        return service.close(idComanda);
    }

    @DeleteMapping(path = "/{idComanda}")
    public void delete(@PathVariable int idComanda) {
        service.delete(idComanda);
    }

    @GetMapping
    public List<Map<String, Object>> elenco(@RequestParam(required = false) Stato stato, @RequestParam(required = false) Integer idTavolo) {
        return service.elenco(stato, idTavolo);
    }
}
