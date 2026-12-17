package com.ristorante.prova.dao;

import java.util.List;

import com.ristorante.prova.entities.Comanda;

public interface ComandaDao {
    public Comanda selectById(int idComanda);

    public List<Comanda> selectAll();

    public void delete(int idComanda);

    public Comanda insert(Comanda comanda);

    public int NextIdPiatto();
}
