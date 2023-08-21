package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.Service.SupplierService;
import com.jas.erp.tierce.model.Supplier;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    @PostMapping("supplier/create")
    public ResponseEntity<Supplier> create(@RequestBody SupplierDTO supplierDTO){
        return new ResponseEntity<>(supplierService.create(supplierDTO), HttpStatus.CREATED);
    }

    @PutMapping("supplier/update")
    public ResponseEntity<Supplier> update(@RequestBody SupplierDTO supplierDTO){
        return new ResponseEntity<>(supplierService.update(supplierDTO), HttpStatus.CREATED);
    }





}
