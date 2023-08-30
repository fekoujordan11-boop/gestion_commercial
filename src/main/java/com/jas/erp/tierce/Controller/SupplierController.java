package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.Service.SupplierService;
import com.jas.erp.tierce.model.Supplier;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    @DeleteMapping("supplier/del/{id}")
    public void deleteById(@PathVariable long id) {supplierService.delete(id);}

    @GetMapping("supplier/list")
    public List<Supplier> list() {return supplierService.list();}

   @GetMapping("supplier/{id}")
    public Optional<Supplier> supplierById(@PathVariable long id) {return supplierService.supplierById(id);}

    @PostMapping("supplier/create")
    public ResponseEntity<Supplier> create(@RequestBody SupplierDTO supplierDTO){
        return new ResponseEntity<>(supplierService.create(supplierDTO), HttpStatus.CREATED);
    }

    @PutMapping("supplier/update")
    public ResponseEntity<Supplier> update(@RequestBody SupplierDTO supplierDTO){
        return new ResponseEntity<>(supplierService.update(supplierDTO), HttpStatus.CREATED);
    }

    @PatchMapping("supplier/updateStatus/supId/{id}")
    public ResponseEntity<Supplier> updateStatus(@RequestBody SupplierDTO supplierDTO, @PathVariable long id){
        return new ResponseEntity<>(supplierService.updateStatus(supplierDTO,id),HttpStatus.OK);
    }



}
