package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.model.Customer;
import org.apache.catalina.LifecycleState;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    Customer create(CustomerDTO customerDTO);
    Customer update(CustomerDTO customerDTO);
    void delete(long id);
    Optional<Customer> customerById(long id);
    List<Customer> listCustomer();
    Customer updateStatus(CustomerDTO customerDTO, long id);
}
