package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.CustomerRepo;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityExistsException;

@Service
@AllArgsConstructor
public class CustomerImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final MoralPersonRepo moralPersonRepo;


    @Override
    public Customer create(CustomerDTO customerDTO) {

        Customer cus = new Customer();
        cus.setIsdefault(customerDTO.getIsdefault());
        cus.setStatut(Statuts.ACTIVE);
        MoralPerson mp = moralPersonRepo.findById(customerDTO.getMoral_person()).orElseThrow(EntityExistsException::new);
        cus.setMoral_person(mp);
        return customerRepo.save(cus);
    }

    @Override
    public Customer update(CustomerDTO customerDTO) {
        Customer cus = new Customer();
        cus.setId(customerDTO.getId());
        cus.setIsdefault(customerDTO.getIsdefault());
        cus.setStatut(Statuts.ACTIVE);
        MoralPerson mp = moralPersonRepo.findById(customerDTO.getMoral_person()).orElseThrow(EntityExistsException::new);
        cus.setMoral_person(mp);
        return customerRepo.save(cus);
    }

    @Override
    public void delete(long id) {customerRepo.deleteById(id);}
}
