package com.jas.erp.tierce.Service.Implements;


import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Mappers.ContactMappers;
import com.jas.erp.tierce.Repository.ContactRepo;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Service.ContactService;
import com.jas.erp.tierce.model.Contact;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.Statuts.ACTIVE;

@Service
@AllArgsConstructor
public class ContactImpl implements ContactService {

    private final ContactRepo contactRepo;
    private final PersonRepo personRepo;

    private final ContactMappers contactMappers;


    @Override
    public Contact add(ContactDTO contactDTO, long personId) {
        Contact contact = new Contact();
        Person person = findByPerson(personId);
        contactMappers.mapToDto(contactDTO,person);
        contact.setStatuts(ACTIVE);
        return contactRepo.save(contact);
    }

    @Override
    public Contact update(ContactDTO contactDTO, long id, long personId) {
        Contact contact = findContactById(id);
        Person person = findByPerson(personId);
        contactMappers.mapToUpdate(contactDTO,contact,person);
        return contactRepo.save(contact);
    }

    private Contact findContactById(long id){return contactRepo.findById(id).orElseThrow(()-> new ApiRequestException("contact not found"));}
    private Person findByPerson(long id){return personRepo.findById(id).orElseThrow(()-> new ApiRequestException("person not found"));}

    @Override
    public void delete(long id) {contactRepo.deleteById(id);}

    @Override
    public Optional<Contact> contactById(long id) {return contactRepo.findById(id);}

    @Override
    public List<Contact> listContact() {return contactRepo.findAll();}

    @Override
    public Contact changeStatus(long contactId, ContactDTO contactDTO) {
        Contact contact = findContactById(contactId);
        contact.setStatuts(contactDTO.getStatuts());
        return contactRepo.save(contact);
    }
}
