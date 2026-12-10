package com.spring.rubrica.rubrica.dao;

import java.util.List;

import com.spring.rubrica.rubrica.entity.Contatto;
import com.spring.rubrica.rubrica.entity.Rubrica;

public interface DAORubrica {
    // metodi CRUD

    public void insert(Rubrica rubrica);

    public Rubrica selectById(int id);

    public List<Rubrica> selectAll();

    public Rubrica deleteByID(int id);

    public void insertContact(int idRubrica, Contatto contatto);

    public Contatto selectContById(int idRubrica, int idContatto);

    public List<Contatto> selectAllCont(int idRubrica);

    public Contatto deleteCont(int idRubrica, int idContatto);
}
