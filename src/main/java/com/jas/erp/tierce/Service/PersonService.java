package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.Person;

import java.util.List;

public interface PersonService {

    Person create(PersonDTO personDTO);
    Person update(PersonDTO personDTO);
    void delete(long id);
    List<Person> liste();
}
