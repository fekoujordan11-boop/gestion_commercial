package com.jas.erp.inventory.controllers;


import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.Services.StocksEntryService;
import com.jas.erp.inventory.models.StocksEntry;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/kyria")
@AllArgsConstructor
@RestController
public class StockEntryControllers {

    private final StocksEntryService steService;

    @PostMapping("entry/add/mag/{magId}/prod/{prodId}")
    public ResponseEntity<StocksEntry> addStock(@RequestBody StocksEntryDTO stocksEntryDTO,@PathVariable int magId,@PathVariable long prodId){
        return new ResponseEntity<>(steService.addStock(stocksEntryDTO,magId,prodId), HttpStatus.CREATED);
    }
}
