package com.spring.rubrica.rubrica.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.rubrica.rubrica.entity.Contatto;
import com.spring.rubrica.rubrica.entity.Rubrica;

@Repository // serve metterlo per gestire la persistenza e serve per poter iniettare il dao nella service
public class DAORubricaImpl implements DAORubrica {

    // la "new" fa si che non si debba mettere nel costruttore
    private HashMap<Integer, Rubrica> mappa = new HashMap<>();

    @Override
    public Rubrica deleteByID(int id) {
        Rubrica trovata = mappa.remove(id); // di base "remove" restituisce null se non trova nulla

        if (trovata == null) {
            throw new RuntimeException("è null T_T.");
        } else {
            return trovata;
        }
    }

    @Override
    public void insert(Rubrica rubrica) {
        if (!mappa.containsKey(rubrica.getId())) {
            mappa.put(rubrica.getId(), rubrica);
        } else {
            throw new RuntimeException("Id rubrica già presente.");
        }
    }

    @Override
    public List<Rubrica> selectAll() {
        return new ArrayList<>(mappa.values()); // alle brutte ritorna una lista vuota
    }

    @Override
    public Rubrica selectById(int id) {
        Rubrica trovata = mappa.get(id);

        if (trovata == null) {
            throw new RuntimeException("è null T_T.");
        } else {
            return trovata;
        }
    }

    @Override
    public Contatto deleteCont(int idRubrica, int idContatto) {
        Rubrica rubrica = selectById(idRubrica);

        Contatto contatto = rubrica.getListaContatti()
                .stream()
                .filter(
                        c -> c.getId() == idContatto)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("è null T_T"));

        rubrica.getListaContatti().remove(contatto);
        return contatto;
    }

    @Override
    public void insertContact(int idRubrica, Contatto contatto) {
        Rubrica rubrica = selectById(idRubrica);

        if (!rubrica.getListaContatti().contains(contatto)) {
            rubrica.getListaContatti().add(contatto);
        } else {
            throw new RuntimeException("Già lo contiene");
        }
    }

    @Override
    public List<Contatto> selectAllCont(int idRubrica) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Contatto selectContById(int idRubrica, int idContatto) {
        // TODO Auto-generated method stub
        return null;
    }

}
