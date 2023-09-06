package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.model.Person;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;

public interface PersonService {

    Person create(PersonDTO personDTO);
    Person update(PersonDTO personDTO);
    void delete(long id);
    void initPerson()throws ParseException;
    Optional<Person> personById(long id);
    List<Person> listPerson();
    Person updateStatus(PersonDTO personDTO, long id);
}
