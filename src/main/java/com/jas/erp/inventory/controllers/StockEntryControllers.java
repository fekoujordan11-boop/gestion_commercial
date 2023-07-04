package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.Services.StockEntryService;
import com.jas.erp.inventory.models.StocksEntry;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/entry")
@AllArgsConstructor
@RestController
public class StockEntryControllers {

    private final StockEntryService steService;

    @PostMapping("/add/{prodId}/{stkId}")
    public ResponseEntity<StocksEntry> addStock(@RequestBody StocksEntryDTO stocksEntryDTO, @PathVariable long prodId ,@PathVariable long stkId){
        return new ResponseEntity<>(steService.addStock(stocksEntryDTO,prodId,stkId), HttpStatus.CREATED);
    }

}
