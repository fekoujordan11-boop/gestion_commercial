package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Services.StockRemovalService;
import com.jas.erp.inventory.models.StockRemoval;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class StockRemovalControllers {

    private final StockRemovalService strService;

    @PostMapping("remove/add/mag/{magId}/prod/{prodId}")
    public ResponseEntity<StockRemoval> addSort(@RequestBody StockRemovalDTO stockRemovalDTO, @PathVariable int magId, @PathVariable long prodId){
        return new ResponseEntity<>(strService.addSort(stockRemovalDTO,magId,prodId), HttpStatus.CREATED);
    }

    @PostMapping("remove/transfer/magOut/{magOut}/magin/{magIn}/prod/{prodId}")
    public void transfer(@RequestBody StockRemovalDTO stockRemovalDTO, @PathVariable int magOut, @PathVariable int magIn, @PathVariable long prodId){
        strService.transfer(stockRemovalDTO,magOut,magIn,prodId);
    }
}
