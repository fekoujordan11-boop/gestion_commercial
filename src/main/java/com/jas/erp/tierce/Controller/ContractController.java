package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Service.Contractservice;
import com.jas.erp.tierce.model.Contract;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class ContractController {

    private final Contractservice contractservice;


    @GetMapping("contract/{id}")
    public Optional<Contract> contractById(@PathVariable long id) {return contractservice.contractById(id);}

    @GetMapping("contract/list")
    public List<Contract> listContract() {return contractservice.listConctract();}

    @DeleteMapping("contract/del/{id}")
    public void delete(@PathVariable long id){contractservice.delete(id);}

    @PostMapping("contract/create/employee/{emId}")
    public ResponseEntity<Contract> create(@RequestBody ContractDTO contractDTO, @PathVariable long emId){
        return new ResponseEntity<>(contractservice.create(contractDTO,emId), HttpStatus.CREATED);
    }

    @PutMapping("contract/update/contract/{id}/employee/{emId}")
    public ResponseEntity<Contract> update(@RequestBody ContractDTO contractDTO, @PathVariable long id, @PathVariable long emId){
        return new ResponseEntity<>(contractservice.update(contractDTO,id,emId), HttpStatus.CREATED);
    }


}
