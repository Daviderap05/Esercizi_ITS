package com.finale2.spedizioni.dao.interfaces;

import java.util.List;

import com.finale2.spedizioni.dto.DestinazioneDto;
import com.finale2.spedizioni.entities.Destinazione;

public interface DestinazioneDao {
    // un solo id perché gli id della mappa e degli oggetti saranno uguali

    public Destinazione selectById(int id);

    public List<Destinazione> selectAll();

    public Destinazione delete(int id);

    public Destinazione create(DestinazioneDto dest);
}
