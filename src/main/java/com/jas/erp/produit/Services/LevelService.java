package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.LevelDTO;
import com.jas.erp.produit.Models.Level;


import java.util.List;
import java.util.Optional;

public interface LevelService {
    Level createLevel(LevelDTO levelDTO);
    Level updateLevel(LevelDTO levelDTO);
    Optional<Level> getLevel(Long lvl_id);
    List<Level> AllLevels();
    void deleteLevel(Long lvl_id);
}
