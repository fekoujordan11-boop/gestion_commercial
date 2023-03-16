package com.gestion_commerciale.gestion_produit.Services.Impl;

import com.gestion_commerciale.gestion_produit.DTOS.LevelDTO;
import com.gestion_commerciale.gestion_produit.Models.Level;
import com.gestion_commerciale.gestion_produit.Repositories.LevelRepo;
import com.gestion_commerciale.gestion_produit.Services.LevelService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class LevelServiceImpl implements LevelService {

    private final LevelRepo levelRepo;

    @Override
    public Level createLevel(LevelDTO levelDTO) {
        Level level = new Level();
        level.setDescription(levelDTO.getDescription());
        level.setLevel(levelDTO.getLevel());
        levelRepo.save(level);
        return level;
    }

    @Override
    public Level updateLevel(LevelDTO levelDTO) {
        Level level = new Level();
        level.setLvl_id(levelDTO.getLvl_id());
        level.setDescription(levelDTO.getDescription());
        level.setLevel(levelDTO.getLevel());
        levelRepo.save(level);
        return level;
    }

    @Override
    public Optional<Level> getLevel(Long lvl_id) {
        return levelRepo.findById(lvl_id);
    }

    @Override
    public List<Level> AllLevels() {
        return levelRepo.findAll();
    }

    @Override
    public void deleteLevel(Long lvl_id) {
       levelRepo.deleteById(lvl_id);
    }
}
