package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;
import org.mapstruct.Mapper;

@Mapper
public interface ContactMapper {
    Contact mapToContactDTO(ContactDTO contactDTO);
    ContactDTO mapToContact(Contact contact);
}
