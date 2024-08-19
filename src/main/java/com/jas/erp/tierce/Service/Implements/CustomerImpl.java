package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Mappers.CustomerMappers;
import com.jas.erp.tierce.Mappers.MoralPersonMappers;
import com.jas.erp.tierce.Repository.CustomerRepo;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Response.CustomerResponse;
import com.jas.erp.tierce.Response.CustomerResponseUpdate;
import com.jas.erp.tierce.Response.MoralPersonResponse;
import com.jas.erp.tierce.Response.MoralPersonResponseUpdate;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.jas.erp.tierce.Enums.DefaultPerson.MORALE;



@Service
@AllArgsConstructor
public class CustomerImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final MoralPersonService mpService;
    private final CustomerMappers customerMappers;
    private final MoralPersonMappers moralPersonMappers;
    private final MoralPersonRepo moralPersonRepo;

    @Override
    public Customer create(@Valid CustomerDTO customerDTO) {
        Customer customer = new Customer();
        customer.setIsDefault(customerDTO.getIsDefault());
        customer.setStatus(Statuts.DISABLE);
        setDefaultPerson(customerDTO,customer);
        return customerRepo.save(customer);
    }

    @Transactional
    @Override
    public Customer update(@Valid CustomerDTO customerDTO, long customerId, long moralId) {
        Customer customer = findById(customerId);
        setDefaultPersonUpdate(customerDTO,customer,moralId);
        customerMappers.mapToUpdate(customerDTO,customer);
        return customerRepo.save(customer);
    }

    @Override
    public void delete(long id) {customerRepo.deleteById(id);}

    @Override
    public CustomerResponse customerById(long id) {
        Customer customer = findById(id);
        return customerMappers.mapToEntity(customer);
    }

    @Override
    public List<CustomerResponse> listCustomer() {
        List<Customer> listCustomer = customerRepo.findAll();
        return listCustomer.stream().map(customerMappers::mapToEntity).collect(Collectors.toList());
    }

    @Override
    public CustomerResponseUpdate updateStatus(CustomerDTO customerDTO, long id) {
        Customer customer = findById(id);
        customer.setStatus(customerDTO.getStatus());
        customerRepo.save(customer);
        return customerMappers.mapToEntityUpdate(customer);
    }

    private Customer findById(long id){return customerRepo.findById(id).orElseThrow(() -> new ApiRequestException("not found"));}

    private void setDefaultPersonUpdate(CustomerDTO customerDTO, Customer customer, long moralId){
        if (customerDTO.getIsDefault() == MORALE) {//BLOCKED,ACTIVE
            MoralPerson moralPerson = mpService.update(customerDTO.getMoralPerson(),moralId);
            customer.setMoralPerson(moralPerson);
        }
    }

    private void setDefaultPerson(@Valid CustomerDTO customerDTO, Customer customer){
        if (customerDTO.getIsDefault() == MORALE) {
            MoralPersonDTO moralPersonDTO = customerDTO.getMoralPerson();
            MoralPerson moralPerson = mpService.create(moralPersonDTO);
            customer.setMoralPerson(moralPerson);
        }
    }

}
