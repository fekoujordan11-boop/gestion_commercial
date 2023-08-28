package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.Repository.CustomerRepo;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.DefaultPerson.MORALE;
import static com.jas.erp.tierce.Enums.Statuts.DISABLED;

@Service
@AllArgsConstructor
public class CustomerImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final MoralPersonService mpService;

    @Override
    public Customer create(CustomerDTO customerDTO) {

        Customer cus = new Customer();
        cus.setIsDefault(customerDTO.getIsDefault());
        cus.setStatuts(DISABLED);
        if (customerDTO.getIsDefault() == MORALE) {
            MoralPerson mp = mpService.create(customerDTO.getMoral_person());
            cus.setMoral_person(mp);
        }
        return customerRepo.save(cus);
    }

    @Override
    public Customer update(CustomerDTO customerDTO) {
        Customer cus = new Customer();
        cus.setId(customerDTO.getId());
        cus.setIsDefault(customerDTO.getIsDefault());
        cus.setStatuts(DISABLED);
        if (customerDTO.getIsDefault() == MORALE) {
            MoralPerson mp = mpService.update(customerDTO.getMoral_person());
            cus.setMoral_person(mp);
        }
        return customerRepo.save(cus);
    }

    @Override
    public void delete(long id) {customerRepo.deleteById(id);}

    @Override
    public Optional<Customer> customerById(long id) {return customerRepo.findById(id);}

    @Override
    public List<Customer> listCustomer() {return customerRepo.findAll();}

    @Override
    public Customer updateStatus(CustomerDTO customerDTO, long id) {
        Customer cost = customerRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        cost.setStatuts(customerDTO.getStatuts());
        return customerRepo.save(cost);
    }
}
