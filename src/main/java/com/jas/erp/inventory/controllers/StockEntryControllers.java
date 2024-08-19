package com.jas.erp.inventory.controllers;


import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.Response.StockEntryUpdateResponse;
import com.jas.erp.inventory.Services.StocksEntryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/kyria")
@AllArgsConstructor
@RestController
public class StockEntryControllers {

    private final StocksEntryService steService;


    @PostMapping("entry/add/mag/{magId}/prod/{prodId}")
    public ResponseEntity<StockEntryResponse> addStock(@RequestBody StocksEntryDTO stocksEntryDTO, @PathVariable int magId, @PathVariable long prodId){
        return new ResponseEntity<>(steService.addStock(stocksEntryDTO,magId,prodId), HttpStatus.CREATED);
    }

    @PutMapping("entry/update/{steId}/mag/{magId}/prod/{proId}")
    public ResponseEntity<StockEntryUpdateResponse> update(@RequestBody StocksEntryDTO stocksEntryDTO, @PathVariable long steId, @PathVariable int magId, @PathVariable long proId){
        return new ResponseEntity<>(steService.updateStock(stocksEntryDTO,steId,magId,proId), HttpStatus.CREATED);
    }

    @GetMapping("entry/stockEntry/{id}")
    public StockEntryResponse stockById(@PathVariable long id){return steService.getById(id);}

    @GetMapping("entry/stockEntryAll")
    public List<StockEntryResponse> AllStockEntry(){return steService.AllStockEntry();}

      @GetMapping("entry/stockEntryAllByproduct/{id}")
    public List<StockEntryResponse> AllStockEntryByProduct(@PathVariable long id){
        return steService.getProdByStock(id);}




    @DeleteMapping("entry/delete/stock/{steId}/prod/{prodId}")
    public void deleteStock(@PathVariable long steId, @PathVariable long prodId){
        steService.deleteStock(steId,prodId);
    }


}
