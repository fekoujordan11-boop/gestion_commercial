package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;
import com.jas.erp.tierce.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface ContactMappers {

    Contact mapToDto(ContactDTO contactDTO,Person person);

    @Mapping(target = "contactId", ignore = true)
    @Mapping(target = "statuts", ignore = true)
    Contact mapToUpdate(ContactDTO contactDTO, @MappingTarget Contact contact, Person person);
}
