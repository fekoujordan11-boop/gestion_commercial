package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.model.Person;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:52:26+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class PersonMapperImpl implements PersonMapper {

    @Override
    public Person mapToPersonDTO(PersonDTO personDTO) {
        if ( personDTO == null ) {
            return null;
        }

        Person person = new Person();

        person.setId( personDTO.getId() );
        person.setBankAccountNumber( personDTO.getBankAccountNumber() );
        person.setBankName( personDTO.getBankName() );
        person.setDescription( personDTO.getDescription() );
        person.setGender( personDTO.getGender() );
        person.setIdCardDumber( personDTO.getIdCardDumber() );
        person.setCreation_date( personDTO.getCreation_date() );
        person.setLast_update( personDTO.getLast_update() );
        person.setName( personDTO.getName() );
        person.setPrenoms( personDTO.getPrenoms() );
        person.setStatus( personDTO.getStatus() );

        return person;
    }

    @Override
    public PersonDTO mapToPerson(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonDTO personDTO = new PersonDTO();

        personDTO.setId( person.getId() );
        personDTO.setBankAccountNumber( person.getBankAccountNumber() );
        personDTO.setBankName( person.getBankName() );
        personDTO.setDescription( person.getDescription() );
        personDTO.setGender( person.getGender() );
        personDTO.setIdCardDumber( person.getIdCardDumber() );
        personDTO.setCreation_date( person.getCreation_date() );
        personDTO.setLast_update( person.getLast_update() );
        personDTO.setName( person.getName() );
        personDTO.setPrenoms( person.getPrenoms() );
        personDTO.setStatus( person.getStatus() );

        return personDTO;
    }
}
