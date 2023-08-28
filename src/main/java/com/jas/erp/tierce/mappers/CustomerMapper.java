package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.model.Customer;
import org.mapstruct.Mapper;

@Mapper
public interface CustomerMapper {
    Customer mapToCustomerDTO(CustomerDTO customerDTO);
    CustomerDTO mapToCustomer(Customer customer);
}
