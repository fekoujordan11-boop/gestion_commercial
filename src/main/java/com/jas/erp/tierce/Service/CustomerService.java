package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.Customer;

public interface CustomerService {

    Customer create(CustomerDTO customerDTO);
    Customer update(CustomerDTO customerDTO);
    void delete(long id);

}
