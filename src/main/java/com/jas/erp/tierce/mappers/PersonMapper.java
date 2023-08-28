package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.model.Person;
import org.mapstruct.Mapper;

@Mapper
public interface PersonMapper {
    Person mapToPersonDTO(PersonDTO personDTO);
    PersonDTO mapToPerson(Person person);
}
