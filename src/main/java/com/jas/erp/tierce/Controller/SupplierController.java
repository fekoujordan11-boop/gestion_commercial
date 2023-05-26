package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.Service.SupplierService;
import com.jas.erp.tierce.model.Supplier;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/supplier")
@AllArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    @PostMapping("/create")
    public ResponseEntity<Supplier> create(@RequestBody SupplierDTO supplierDTO, MoralPersonDTO moralPersonDTO ){
        return new ResponseEntity<>(supplierService.create(supplierDTO,moralPersonDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Supplier> update(@RequestBody SupplierDTO supplierDTO, MoralPersonDTO moralPersonDTO ){
        return new ResponseEntity<>(supplierService.update(supplierDTO,moralPersonDTO), HttpStatus.CREATED);
    }





}
