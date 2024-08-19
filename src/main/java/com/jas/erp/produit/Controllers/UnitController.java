package com.jas.erp.produit.Controllers;

import com.jas.erp.produit.DTOS.UnitDTO;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Services.UnitService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class UnitController {

    private final UnitService unitService;

    @PostMapping("/unit/create")
    public ResponseEntity<Unit> createUnit(@RequestBody UnitDTO unitDTO){
        return new ResponseEntity<>(unitService.createUnit(unitDTO), HttpStatus.OK);
    }

    @PutMapping("/unit/update/{id}")
    public ResponseEntity<Unit> updateUnit(@RequestBody UnitDTO unitDTO,@PathVariable Long id){
        return new ResponseEntity<>(unitService.updateUnit(unitDTO,id), HttpStatus.OK);
    }

    @GetMapping("/unitAll")
    public List<Unit> getAllUnit(){
        return unitService.getAllUnit();
    }

    @GetMapping ("/unit/{id}")
    public ResponseEntity<Unit> GetUnitById(@PathVariable Long id){
        return new ResponseEntity<>(unitService.getById(id), HttpStatus.OK);
    }


    @DeleteMapping ("/unit/delete/{id}")
    public void delete(@PathVariable Long id){
        unitService.deleteUnit(id);
    }




}
