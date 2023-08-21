package com.jas.erp.produit.Controllers;

import com.jas.erp.produit.DTOS.LevelDTO;
import com.jas.erp.produit.Models.Level;
import com.jas.erp.produit.Services.LevelService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class LevelController {

    private final LevelService levelService;

    @PostMapping("/level/add")
    public ResponseEntity<Level> addLevel(@RequestBody LevelDTO levelDTO){
        return new ResponseEntity<>(levelService.createLevel(levelDTO), HttpStatus.CREATED);
    }

    @PostMapping("/level/update")
    public ResponseEntity<Level> update(LevelDTO levelDTO){
        return new ResponseEntity<>(levelService.updateLevel(levelDTO), HttpStatus.CREATED);
    }

    @GetMapping("/level/getLvl")
    public Optional<Level> getLevel(@PathVariable(name = "lvl_id") Long lvl_id){
        return levelService.getLevel(lvl_id);
    }

    @GetMapping("/level/AllLevel")
    public List<Level> AllLevel(){
        return levelService.AllLevels();
    }

    @DeleteMapping("/level/del/{lvl_id}")
    public void deleteLevel(@PathVariable  Long lvl_id){
        levelService.deleteLevel(lvl_id);
    }
}
