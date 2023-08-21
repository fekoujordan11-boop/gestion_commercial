package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Service.Contractservice;
import com.jas.erp.tierce.model.Contract;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/cont")
@RestController
@AllArgsConstructor
public class ContractController {

    private final Contractservice contractservice;

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id){contractservice.delete(id);}

    @PostMapping("/create/employee/{emId}")
    public ResponseEntity<Contract> create(@RequestBody ContractDTO contractDTO, @PathVariable long emId){
        return new ResponseEntity<>(contractservice.create(contractDTO,emId), HttpStatus.CREATED);
    }

    @PutMapping("/update/contract/{id}/employee/{emId}")
    public ResponseEntity<Contract> update(@RequestBody ContractDTO contractDTO, @PathVariable long id, @PathVariable long emId){
        return new ResponseEntity<>(contractservice.update(contractDTO,id,emId), HttpStatus.CREATED);
    }


}
