package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Repository.CustomerRepo;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final MoralPersonService mpservice;
    private final MoralPersonRepo mpRepo;


    @Override
    public Customer create(CustomerDTO customerDTO, MoralPersonDTO moralPersonDTO) {

        Customer cus = new Customer();
        cus.setIsdefault(customerDTO.getIsdefault());
        cus.setStatut(customerDTO.getStatuts());
        MoralPerson mp = new MoralPerson();
        cus.setMoral_person(mp);
        return customerRepo.saveAndFlush(cus);

    }

    @Override
    public Customer update(CustomerDTO customerDTO, MoralPersonDTO moralPersonDTO) {
        Customer cus = new Customer();
        cus.setId(customerDTO.getId());
        cus.setIsdefault(customerDTO.getIsdefault());
        cus.setStatut(customerDTO.getStatuts());
        MoralPerson mp = mpservice.update(moralPersonDTO);
        cus.setMoral_person(mp);
        return customerRepo.save(cus);
    }

    @Override
    public void delete(long id) {customerRepo.deleteById(id);}
}
