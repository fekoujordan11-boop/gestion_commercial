package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Customer;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class CustomerController {

    private  final CustomerService customerService;
    private final MoralPersonService moralPersonService;

    @DeleteMapping("customer/{id}")
    public void delete(@PathVariable long id){customerService.delete(id);}

    @PostMapping("customer/create")
    public ResponseEntity<Customer> create(@RequestBody CustomerDTO customerDTO){
        return new ResponseEntity<>(customerService.create(customerDTO),HttpStatus.CREATED);
    }

    @PutMapping("customer/update")
    public ResponseEntity<Customer> update(@RequestBody CustomerDTO customerDTO){
        return new ResponseEntity<>(customerService.update(customerDTO), HttpStatus.CREATED);
    }

}
