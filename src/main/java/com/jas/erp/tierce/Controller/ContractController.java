package com.jas.erp.tierce.Controller;

import com.jas.erp.commande.Models.Commande;
import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Service.Contractservice;
import com.jas.erp.tierce.model.Contract;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/cont")
@RestController
@AllArgsConstructor
public class ContractController {

    private final Contractservice contractservice;

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id){contractservice.delete(id);}

    @PostMapping("/create")
    public ResponseEntity<Contract> create(@RequestBody ContractDTO contractDTO){
        return new ResponseEntity<>(contractservice.create(contractDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Contract> update(@RequestBody ContractDTO contractDTO){
        return new ResponseEntity<>(contractservice.update(contractDTO), HttpStatus.CREATED);
    }


}
