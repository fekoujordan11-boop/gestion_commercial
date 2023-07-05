package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StockDTO;
import com.jas.erp.inventory.Services.StockService;
import com.jas.erp.inventory.models.Stock;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/stock")
@AllArgsConstructor
@RestController
public class StockControllers {

    private final StockService stockService;

    @PostMapping("/add")
     public ResponseEntity<Stock> add(@RequestBody StockDTO stockDTO, int mag_id){
         return new ResponseEntity<>(stockService.addStock(stockDTO,mag_id), HttpStatus.CREATED);
     }
}
