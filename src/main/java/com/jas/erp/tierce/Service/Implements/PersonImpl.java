package com.jas.erp.tierce.Service.Implements;


import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.Statuts.DISABLED;

@Service
@AllArgsConstructor
public class PersonImpl implements PersonService {

    private final PersonRepo personrepo;


    @Override
    public Person create(PersonDTO personDTO) {
        Person piers = new Person();
        piers.setStatuts(DISABLED);
        return getPerson(personDTO, piers);
    }

    @Override
    public Person update(PersonDTO personDTO) {
        Person piers = new Person();
        piers.setId(personDTO.getId());
        return getPerson(personDTO, piers);
    }

    private Person getPerson(PersonDTO personDTO, Person piers) {
        piers.setBankAccountNumber(personDTO.getBankAccountNumber());
        piers.setBankName(personDTO.getBankName());
        piers.setDescription(personDTO.getDescription());
        piers.setGender(personDTO.getGender());
        piers.setId_CardDelivranceDate(personDTO.getId_cardDeliveranceDate());
        piers.setIdCardDumber(personDTO.getIdCardDumber());
        piers.setName(personDTO.getName());
        piers.setPrenoms(personDTO.getPrenoms());
        return personrepo.save(piers);
    }

    @Override
    public void delete(long id) {personrepo.deleteById(id);}

    @Override
    public Optional<Person> personById(long id) {return personrepo.findById(id);}

    @Override
    public List<Person> listPerson() {return personrepo.findAll();}

    @Override
    public Person updateStatus(PersonDTO personDTO, long id) {
        Person person = personrepo.findById(id).orElseThrow(EntityNotFoundException::new);
        person.setStatuts(personDTO.getStatuts());
        return personrepo.save(person);
    }

}
