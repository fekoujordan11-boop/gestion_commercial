package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StockInventoryDTO;
import com.jas.erp.inventory.Services.StockInventoryService;
import com.jas.erp.inventory.models.StockInventory;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/inventory")
@RestController
@AllArgsConstructor
public class StockInventoryControllers {

    private final StockInventoryService stiService;

    @PostMapping("/add/{prodId}")
    public ResponseEntity<StockInventory> addInventory(@RequestBody StockInventoryDTO stockInventoryDTO, @PathVariable  long prodId){
        return new ResponseEntity<>(stiService.addInventory(stockInventoryDTO,prodId), HttpStatus.CREATED);
    }

}
