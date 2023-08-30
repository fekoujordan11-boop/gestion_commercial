package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.model.Customer;


public interface CustomerMapper {
    Customer mapToCustomerDTO(CustomerDTO customerDTO);
    CustomerDTO mapToCustomer(Customer customer);
}
