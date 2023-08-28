package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class ContactMapperImpl implements ContactMapper {

    @Override
    public Contact mapToContactDTO(ContactDTO contactDTO) {
        if ( contactDTO == null ) {
            return null;
        }

        Contact contact = new Contact();

        contact.setId( contactDTO.getId() );
        contact.setConEmail( contactDTO.getConEmail() );
        contact.setConFixedPhoneNumber( contactDTO.getConFixedPhoneNumber() );
        contact.setConMobilePhoneNumber( contactDTO.getConMobilePhoneNumber() );
        contact.setConMobilePhoneNumber2( contactDTO.getConMobilePhoneNumber2() );
        contact.setProfessionalEmail( contactDTO.getProfessionalEmail() );
        contact.setStatus( contactDTO.getStatus() );
        contact.setUserId( contactDTO.getUserId() );

        return contact;
    }

    @Override
    public ContactDTO mapToContact(Contact contact) {
        if ( contact == null ) {
            return null;
        }

        ContactDTO contactDTO = new ContactDTO();

        contactDTO.setId( contact.getId() );
        contactDTO.setConEmail( contact.getConEmail() );
        contactDTO.setConFixedPhoneNumber( contact.getConFixedPhoneNumber() );
        contactDTO.setConMobilePhoneNumber( contact.getConMobilePhoneNumber() );
        contactDTO.setConMobilePhoneNumber2( contact.getConMobilePhoneNumber2() );
        contactDTO.setProfessionalEmail( contact.getProfessionalEmail() );
        contactDTO.setStatus( contact.getStatus() );
        contactDTO.setUserId( contact.getUserId() );

        return contactDTO;
    }
}
