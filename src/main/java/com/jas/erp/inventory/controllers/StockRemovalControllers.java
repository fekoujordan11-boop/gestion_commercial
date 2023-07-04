package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Services.StockRemovalService;
import com.jas.erp.inventory.models.StockRemoval;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/remove")
@RestController
@AllArgsConstructor
public class StockRemovalControllers {

    private final StockRemovalService strService;

    @PostMapping("/add/{steId}/{prodId}")
    public ResponseEntity<StockRemoval> addSort(@RequestBody StockRemovalDTO stockRemovalDTO, @PathVariable long steId, @PathVariable long prodId){
        return new ResponseEntity<>(strService.addSort(stockRemovalDTO,steId,prodId), HttpStatus.CREATED);
    }
}
