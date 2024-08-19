package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.CustomerResponse;
import com.jas.erp.tierce.Response.CustomerResponseUpdate;
import com.jas.erp.tierce.model.Customer;
import org.apache.catalina.LifecycleState;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    Customer create(CustomerDTO customerDTO);
    Customer update(CustomerDTO customerDTO, long customerId, long moralId);
    void delete(long id);
    CustomerResponse customerById(long id);
    List<CustomerResponse> listCustomer();
    CustomerResponseUpdate updateStatus(CustomerDTO customerDTO, long id);
}
