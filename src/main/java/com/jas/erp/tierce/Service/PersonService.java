package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.model.Person;

public interface PersonService {

    Person create(PersonDTO personDTO);
    Person update(PersonDTO personDTO);
    void delete(long id);
}
