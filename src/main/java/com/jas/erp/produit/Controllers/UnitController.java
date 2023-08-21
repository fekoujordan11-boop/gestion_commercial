package com.jas.erp.produit.Controllers;

import com.jas.erp.produit.DTOS.UnitDTO;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Services.UnitService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class UnitController {

    private final UnitService unitService;

    @PostMapping("/unit/create")
    public ResponseEntity<Unit> createUnit(@RequestBody UnitDTO unitDTO){
        return new ResponseEntity<>(unitService.createunit(unitDTO), HttpStatus.OK);
    }
}
