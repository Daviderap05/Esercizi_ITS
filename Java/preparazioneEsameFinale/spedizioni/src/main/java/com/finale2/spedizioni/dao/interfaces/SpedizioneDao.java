package com.finale2.spedizioni.dao.interfaces;

import java.util.List;

import com.finale2.spedizioni.entities.Spedizione;

public interface SpedizioneDao {
    // un solo id perché gli id della mappa e degli oggetti saranno uguali

    public Spedizione selectById(int id);

    public List<Spedizione> selectAll();

    public Spedizione delete(int id);

    public Spedizione create(Spedizione dest);

    public int nextIdCollo();
}
