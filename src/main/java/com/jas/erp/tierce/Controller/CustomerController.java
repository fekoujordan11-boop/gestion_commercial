package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Contract;
import com.jas.erp.tierce.model.Customer;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cust")
@AllArgsConstructor
public class CustomerController {

    private  final CustomerService customerService;
    private final MoralPersonService moralPersonService;

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id){customerService.delete(id);}

    @PostMapping("/create")
    public ResponseEntity<Customer> create(@RequestBody CustomerDTO customerDTO, MoralPersonDTO moralPersonDTO){
        return new ResponseEntity<>(customerService.create(customerDTO,moralPersonDTO),HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Customer> update(@RequestBody CustomerDTO customerDTO,  MoralPersonDTO moralPersonDTO){
        return new ResponseEntity<>(customerService.update(customerDTO,moralPersonDTO), HttpStatus.CREATED);
    }

}
