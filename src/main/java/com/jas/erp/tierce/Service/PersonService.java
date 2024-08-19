package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.Response.PersonResponse;
import com.jas.erp.tierce.Response.PersonUpdateResponse;
import com.jas.erp.tierce.model.Person;
import org.springframework.web.multipart.MultipartFile;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;

public interface PersonService {

    Person create(PersonDTO personDTO);
    PersonUpdateResponse update(PersonDTO personDTO, Long id);
    void delete(long id);
    List<Person> listPerson(TypePerson typePerson);
    PersonResponse personById(long id);
    List<Person> listPerson();

    List<Person> allPersonByType(TypePerson typePerson);
    Person updateStatus(PersonDTO personDTO, long id);
}
