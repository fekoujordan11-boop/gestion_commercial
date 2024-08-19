package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.CustomerResponse;
import com.jas.erp.tierce.Response.CustomerResponseUpdate;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Customer;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class CustomerController {

    private  final CustomerService customerService;

    @GetMapping("customer/{id}")
    public CustomerResponse customerById(@PathVariable long id) {return customerService.customerById(id);}

    @GetMapping("customer/list")
    public List<CustomerResponse> listCustomer() {return customerService.listCustomer();}


    @DeleteMapping("customer/del/{id}")
    public void delete(@PathVariable long id){customerService.delete(id);}

    @PostMapping("customer/create")
    public ResponseEntity<Customer> create(@RequestBody CustomerDTO customerDTO){
        return new ResponseEntity<>(customerService.create(customerDTO),HttpStatus.CREATED);
    }

    @PutMapping("customer/update/{customerId}/moral/{moralId}")
    public ResponseEntity<Customer> update(@RequestBody CustomerDTO customerDTO, @PathVariable long customerId, @PathVariable long moralId){
        return new ResponseEntity<>(customerService.update(customerDTO,customerId,moralId), HttpStatus.CREATED);
    }

    @PatchMapping("customer/updateStatus/cusId/{id}")
    public ResponseEntity<CustomerResponseUpdate> updateStatus(@RequestBody CustomerDTO customerDTO, @PathVariable long id){
        return new ResponseEntity<>(customerService.updateStatus(customerDTO,id),HttpStatus.OK);
    }

}
