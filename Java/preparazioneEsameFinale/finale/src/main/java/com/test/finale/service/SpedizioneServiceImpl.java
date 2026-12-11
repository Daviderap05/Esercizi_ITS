package com.test.finale.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.finale.dto.ColloDto;
import com.test.finale.dto.SpedizioneDto;
import com.test.finale.enums.Stato;
import com.test.finale.repository.interfaces.DaoDestinazione;
import com.test.finale.repository.interfaces.DaoSpedizione;
import com.test.finale.service.interfaces.SpedizioneService;

@Service
public class SpedizioneServiceImpl implements SpedizioneService {

    @Autowired
    private DaoSpedizione daoSped;

    @Autowired
    private DaoDestinazione daoDest;

    @Override
    public SpedizioneDto addCollo(Long idSpedizione, ColloDto colloDto) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public SpedizioneDto close(Long idSpedizione) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public SpedizioneDto deleteSpedizione(Long idSpedizione) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public SpedizioneDto open(Long idDestinazione) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Map<String, Long> recapSpedizione(Long idSpedizione) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<SpedizioneDto> selectSpedizioniConStato(Stato stato) {
        // TODO Auto-generated method stub
        return null;
    }
}
