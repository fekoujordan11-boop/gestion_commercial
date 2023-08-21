package com.jas.erp.produit.Controllers;


import com.jas.erp.produit.DTOS.ProductLineDTO;
import com.jas.erp.produit.Models.Productline;
import com.jas.erp.produit.Services.ProductUnitService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class ProductLineController {

    private final ProductUnitService productUnitService;


    @PostMapping("/prodLine/create")
        public ResponseEntity<Productline> create(@RequestBody ProductLineDTO productLineDTO){
        return new ResponseEntity<>(productUnitService.addLine(productLineDTO), HttpStatus.OK);
    }

    @PutMapping("/prodLine/update")
    public ResponseEntity<Productline> Update(@RequestBody ProductLineDTO productLineDTO){
        return new ResponseEntity<>(productUnitService.Update(productLineDTO), HttpStatus.OK);
    }

    @GetMapping("/prodLine/{line_id}")
    public Optional<Productline> getLine(@PathVariable Long line_id){
        return productUnitService.getLine(line_id);
    }

    @GetMapping("/prodLine/All")
    public List<Productline> AllLine(){
        return productUnitService.AllLine();
    }

    @DeleteMapping("/prodLine/del/{line_id}")
    public void delete(@PathVariable Long line_id){
        productUnitService.delete(line_id);
    }
}
