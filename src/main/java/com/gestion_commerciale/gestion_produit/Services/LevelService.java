package com.gestion_commerciale.gestion_produit.Services;

import com.gestion_commerciale.gestion_produit.DTOS.LevelDTO;
import com.gestion_commerciale.gestion_produit.Models.Level;


import java.util.List;
import java.util.Optional;

public interface LevelService {
    Level createLevel(LevelDTO levelDTO);
    Level updateLevel(LevelDTO levelDTO);
    Optional<Level> getLevel(Long lvl_id);
    List<Level> AllLevels();
    void deleteLevel(Long lvl_id);
}
