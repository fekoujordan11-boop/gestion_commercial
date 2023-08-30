package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ResourceBundle;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class SalesRepresentativesController {
    private  final SalesRepresentativesService salesservice;

    @DeleteMapping("sales/{id}")
    public void delete(@PathVariable long id) {salesservice.delete(id);}

    @GetMapping("sales/list")
    public List<SalesRepresentatives> liste() {return salesservice.liste();}

    @PostMapping("sales/create")
    public ResponseEntity<SalesRepresentatives> create(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO){
        return new ResponseEntity<>(salesservice.create(salesRepresentativesDTO), HttpStatus.CREATED);
    }

    @PutMapping("sales/update")
     public ResponseEntity<SalesRepresentatives> update(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO){
        return new ResponseEntity<>(salesservice.update(salesRepresentativesDTO), HttpStatus.CREATED);
    }

    @PatchMapping("sales/updateStatus/saleId/{id}")
    public ResponseEntity<SalesRepresentatives> updateStatus(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO, @PathVariable long id){
        return new ResponseEntity<>(salesservice.updateStatus(salesRepresentativesDTO,id),HttpStatus.OK);
    }


}
