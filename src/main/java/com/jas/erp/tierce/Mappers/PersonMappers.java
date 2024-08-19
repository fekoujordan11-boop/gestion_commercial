package com.jas.erp.tierce.Mappers;


import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Response.PersonResponse;
import com.jas.erp.tierce.Response.PersonUpdateResponse;
import com.jas.erp.tierce.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;



public interface PersonMappers {

    Person mapToEntity(PersonDTO personDTO);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "typePerson", ignore = true)
    Person mapToUpdate(PersonDTO personDTO, @MappingTarget Person person);
    PersonResponse mapToDTO(Person person);
    PersonUpdateResponse mapToResponse(Person person);

    PersonResponse mapToGetById(Person person);



}
