package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.Customer;

public interface CustomerService {

    Customer create(CustomerDTO customerDTO, MoralPersonDTO moralPersonDTO);
    Customer update(CustomerDTO customerDTO, MoralPersonDTO moralPersonDTO);
    void delete(long id);

}
