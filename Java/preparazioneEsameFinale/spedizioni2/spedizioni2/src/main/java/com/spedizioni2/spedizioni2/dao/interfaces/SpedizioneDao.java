package com.spedizioni2.spedizioni2.dao.interfaces;

import java.util.List;

import com.spedizioni2.spedizioni2.entities.Spedizione;

public interface SpedizioneDao {
    public Spedizione selectById(int idSped);

    public List<Spedizione> selectAll();

    public Spedizione delete(int idSped);
    
    public Spedizione insert(Spedizione spedizione);
    
    public int nextIdcollo();
}
