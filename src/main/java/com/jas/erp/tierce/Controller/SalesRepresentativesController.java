package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Response.SalesRepresentativesResponse;
import com.jas.erp.tierce.Response.SalesRepresentativesResponseUpdate;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.ResourceBundle;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class SalesRepresentativesController {
    private  final SalesRepresentativesService salesService;

    @DeleteMapping("sales/{id}")
    public void delete(@PathVariable long id) {salesService.delete(id);}

    @GetMapping("sales/list")
    public List<SalesRepresentativesResponse> liste() {return salesService.getAllSales();}
    @GetMapping("sales/{id}")
    public SalesRepresentativesResponse getSalesById(@PathVariable long id){return salesService.getSaleById(id);}

    @PostMapping("sales/create")
    public ResponseEntity<SalesRepresentatives> create(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO){
        return new ResponseEntity<>(salesService.create(salesRepresentativesDTO), HttpStatus.CREATED);
    }

    @PutMapping("sales/update/{id}")
     public ResponseEntity<SalesRepresentatives> update(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO, @PathVariable long id){
        return new ResponseEntity<>(salesService.update(salesRepresentativesDTO,id), HttpStatus.CREATED);
    }

    @PatchMapping("sales/updateStatus/saleId/{id}")
    public ResponseEntity<SalesRepresentativesResponseUpdate> updateStatus(@RequestBody SalesRepresentativesDTO salesRepresentativesDTO, @PathVariable long id){
        return new ResponseEntity<>(salesService.updateStatus(salesRepresentativesDTO,id),HttpStatus.OK);
    }


}
