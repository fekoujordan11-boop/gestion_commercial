package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sales")
@AllArgsConstructor
public class SalesRepresentativesController {
    private  final SalesRepresentativesService salesservice;

    @DeleteMapping("{id}")
    public void delete(long id) {salesservice.delete(id);}
    @GetMapping
    public List<SalesRepresentatives> liste() {return salesservice.liste();}

    @PostMapping("/create")
    public ResponseEntity<SalesRepresentatives> create(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO){
        return new ResponseEntity<>(salesservice.create(salesRepresentativesDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
     public ResponseEntity<SalesRepresentatives> update(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO){
        return new ResponseEntity<>(salesservice.update(salesRepresentativesDTO), HttpStatus.CREATED);
    }


}
