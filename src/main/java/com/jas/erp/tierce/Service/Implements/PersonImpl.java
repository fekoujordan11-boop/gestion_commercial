package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Repository.Personrepo;
import com.jas.erp.tierce.Service.PersonService;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PersonImpl implements PersonService {

    private final Personrepo personrepo;

    @Override
    public Person create(PersonDTO personDTO) {
        return null;
    }

    @Override
    public Person update(PersonDTO personDTO) {
        return null;
    }

    @Override
    public void delete(long id) {personrepo.deleteById(id);}

    @Override
    public List<Person> liste() {return personrepo.findAll();}
}
