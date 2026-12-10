package com.spring.rubrica.rubrica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rubrica.rubrica.dto.ContattoDTO;
import com.spring.rubrica.rubrica.dto.RubricaDTO;
import com.spring.rubrica.rubrica.service.RubricaService;

@RestController
@RequestMapping(path = "/rubriche")
public class ControllerRubrica {

    @Autowired
    private RubricaService service;

    @PostMapping   //path e consumes sono i default
    public void salva(@RequestBody RubricaDTO rubricaDTO) {
        service.salva(rubricaDTO);
    }

    @GetMapping(path = "/{idRubrica}")
    public RubricaDTO cercaPerID(@PathVariable int idRubrica) {
        return service.cercaPerID(idRubrica);
    }

    @GetMapping
    public List<RubricaDTO> visualizzaTutte() {
        return service.visualizzaTutte();
    }

    @PostMapping(path = "/{idRubrica}/contatti")
    public RubricaDTO carica(@PathVariable int idRubrica, @RequestBody ContattoDTO contattoDTO) {
        return service.carica(idRubrica, contattoDTO);
    }
}
