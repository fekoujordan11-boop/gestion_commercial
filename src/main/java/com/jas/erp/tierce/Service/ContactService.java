package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;
import java.util.Optional;

public interface ContactService {

    Contact add(ContactDTO contactDTO, long persId);
    Contact update(ContactDTO contactDTO, long id, long persId);
    void delete(long id);
    Optional<Contact> contactById(long id);
    List<Contact> listContact();

}
