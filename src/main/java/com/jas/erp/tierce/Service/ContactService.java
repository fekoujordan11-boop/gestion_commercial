package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;


import java.util.List;
import java.util.Optional;

public interface ContactService {

    Contact add(ContactDTO contactDTO, long personId);
    Contact update(ContactDTO contactDTO, long id, long personId);
    void delete(long id);
    Optional<Contact> contactById(long id);
    List<Contact> listContact();
    Contact changeStatus(long contactId, ContactDTO contactDTO);

}
