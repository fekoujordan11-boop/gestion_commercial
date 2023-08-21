package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;

public interface ContactService {

    Contact add(ContactDTO contactDTO, long persId);
    Contact update(ContactDTO contactDTO, long id, long persId);

}
