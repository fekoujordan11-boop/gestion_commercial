package com.jas.erp.tierce.Service.Implements;


import com.jas.erp.tierce.DTO.ContactDTO;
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

@Service
@AllArgsConstructor
public class ContactImpl implements ContactService {

    private final ContactRepo contactRepo;
    private final PersonRepo personRepo;


    @Override
    public Contact add(ContactDTO contactDTO, long piersId) {

        Contact con = new Contact();
        return getContact(contactDTO, piersId, con);
    }

    private Contact getContact(ContactDTO contactDTO, long persId, Contact con) {
        Person piers = personRepo.findById(persId).orElseThrow(EntityNotFoundException::new);
        con.setUserId(piers);
        con.setConEmail(contactDTO.getConEmail());
        con.setConFixedPhoneNumber(contactDTO.getConFixedPhoneNumber());
        con.setConMobilePhoneNumber(contactDTO.getConMobilePhoneNumber());
        con.setConMobilePhoneNumber2(contactDTO.getConMobilePhoneNumber2());
        con.setProfessionalEmail(contactDTO.getProfessionalEmail());
        return contactRepo.save(con);
    }

    @Override
    public Contact update(ContactDTO contactDTO, long id, long piersId) {

        Contact con = contactRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        return getContact(contactDTO, piersId, con);
    }

    @Override
    public void delete(long id) {contactRepo.deleteById(id);}

    @Override
    public Optional<Contact> contactById(long id) {return contactRepo.findById(id);}

    @Override
    public List<Contact> listContact() {return contactRepo.findAll();}
}
