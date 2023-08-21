package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StockInventoryDTO;
import com.jas.erp.inventory.Services.StockInventoryService;
import com.jas.erp.inventory.models.StockInventory;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class StockInventoryControllers {

    private final StockInventoryService stiService;

    @PostMapping("inventory/add/{prodId}")
    public ResponseEntity<StockInventory> addInventory(StockInventoryDTO stockInventoryDTO, @PathVariable  long prodId){
        return new ResponseEntity<>(stiService.addInventory(stockInventoryDTO,prodId), HttpStatus.CREATED);
    }

    @GetMapping("inventory/print/{prodId}")
    public String printPdf(HttpServletResponse response, @PathVariable long prodId, @RequestParam("startDate") @DateTimeFormat(pattern="yyyy-MM-dd") Date startDate, @RequestParam("endDate") @DateTimeFormat(pattern="yyyy-MM-dd") Date endDate) throws IOException {
        response.setContentType("application/pdf");
        return stiService.printPdf(response, prodId,startDate,endDate);
    }

}
