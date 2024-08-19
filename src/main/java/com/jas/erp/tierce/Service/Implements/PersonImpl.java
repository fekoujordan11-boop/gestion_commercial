package com.jas.erp.tierce.Service.Implements;



import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.PersonDTO;

import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.Mappers.PersonMappers;

import com.jas.erp.tierce.Mappers.SalesRepresentativesMappers;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Response.*;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;


import java.util.ArrayList;
import java.util.List;

import static com.jas.erp.tierce.Enums.Statuts.ACTIVE;
import static com.jas.erp.tierce.Enums.TypePerson.*;


@Service
@AllArgsConstructor
public class PersonImpl implements PersonService {

    private final PersonRepo personrepo;
    private final PersonMappers personMappers;

    private final EmployeeService employeeService;

    private final SalesRepresentativesService saleService;

    private final SupplierService supplierService;

    private final CustomerService customerService;

    private final SalesRepresentativesMappers salesRepresentativesMappers;


    @Override
    public Person create(PersonDTO personDTO) {
        Person person = personMappers.mapToEntity(personDTO);
        person.setStatus(ACTIVE);
        switchPerson(personDTO,person);
        return personrepo.save(person);
            }

            private void switchPerson(PersonDTO personDTO,Person person){
                switch (personDTO.getTypePerson()){
                    case EMPLOYEE:
                        Employee employee = employeeService.create(personDTO.getEmployee());
                        person.setEmployee(employee);
                        break;
                    case SALESREPRESENTATIVE:
                        SalesRepresentatives salesRepresentatives = saleService.create(personDTO.getSales());
                        person.setSales(salesRepresentatives);
                        break;
                    case CUSTOMER:
                        Customer customer = customerService.create(personDTO.getCustomer());
                        person.setCustomer(customer);
                        break;
                    case SUPPLIER:
                        Supplier supplier = supplierService.create(personDTO.getSupplier());
                        person.setSupplier(supplier);
                        break;
                    default:
                        throw new ApiRequestException("Unexcepted value:" + personDTO.getTypePerson());
                }
            }

    @Override
    public PersonUpdateResponse update(PersonDTO personDTO, Long id) {
        Person piers = findByPerson(id);
        personMappers.mapToUpdate(personDTO,piers);
        personrepo.save(piers);
        return personMappers.mapToResponse(piers);
    }



    @Override
    public void delete(long id) {personrepo.deleteById(id);}

    @Override
    public PersonResponse personById(long id) {
        Person person = findByPerson(id);
        return personMappers.mapToGetById(person);
    }

    @Override
    public List<Person> listPerson() {return personrepo.findAll();}

    @Override
    public List<Person> allPersonByType(TypePerson typePerson) {
        if (typePerson == EMPLOYEE || typePerson == CUSTOMER || typePerson == SUPPLIER || typePerson == SALESREPRESENTATIVE){
            return personrepo.findPersonByTypePerson(typePerson);
        }
        throw  new ApiRequestException("person not found");
    }

    @Override
    public Person updateStatus(PersonDTO personDTO, long id) {
        Person person = findByPerson(id);
        person.setStatus(personDTO.getStatus());
        return personrepo.save(person);
    }

    @Override
    public List<Person> listPerson(TypePerson typePerson) {
        List<Person> resultList = new ArrayList<>();
        switch (typePerson) {
            case EMPLOYEE :
                List<Person> employeeList = personrepo.findPersonByEmployee(typePerson);
                resultList.addAll(employeeList);
                break;
            case CUSTOMER :
                List<Person> customerList = personrepo.findPersonByCustomer(typePerson);
                resultList.addAll(customerList);
                break;
            case SALESREPRESENTATIVE :
                List<Person> salesList = personrepo.findPersonBySales(typePerson);
                resultList.addAll(salesList);
                break;
            case SUPPLIER :
                List<Person> supplierList = personrepo.findPersonBySupplier(typePerson);
                resultList.addAll(supplierList);
                break;
            default:
                throw new ApiRequestException("Unexcepted value");
        }
        return resultList;
    }

    private Person findByPerson(long id){return personrepo.findById(id).orElseThrow(()-> new ApiRequestException("person not found"));}



}
