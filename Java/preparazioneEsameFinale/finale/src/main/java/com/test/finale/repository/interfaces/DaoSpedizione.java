package com.test.finale.repository.interfaces;

import java.util.List;

import com.test.finale.entities.Spedizione;

public interface DaoSpedizione {
    public Spedizione create(Spedizione Spedizione);

    public List<Spedizione> selectAll();

    public Spedizione selectById(Long idSpedizione);

    public Spedizione delete(Long idSpedizione);

    // serve per la gestione dell'id del collo
    public Long nextIdCollo();
}
