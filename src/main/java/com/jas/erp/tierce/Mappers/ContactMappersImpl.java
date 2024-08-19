package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.model.Contact;
import com.jas.erp.tierce.model.Person;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class ContactMappersImpl implements ContactMappers {

    @Override
    public Contact mapToDto(ContactDTO contactDTO, Person person) {
        if ( contactDTO == null && person == null ) {
            return null;
        }

        Contact contact = new Contact();

        if ( contactDTO != null ) {
            contact.setContactId( contactDTO.getContactId() );
            contact.setEmail( contactDTO.getEmail() );
            contact.setMobilePhoneNumber( contactDTO.getMobilePhoneNumber() );
            contact.setMobilePhoneNumber2( contactDTO.getMobilePhoneNumber2() );
            contact.setProfessionalEmail( contactDTO.getProfessionalEmail() );
            contact.setStatuts( contactDTO.getStatuts() );
        }
        contact.setPerson( person );

        return contact;
    }

    @Override
    public Contact mapToUpdate(ContactDTO contactDTO, Contact contact, Person person) {
        if ( contactDTO == null && person == null ) {
            return contact;
        }

        if ( contactDTO != null ) {
            contact.setEmail( contactDTO.getEmail() );
            contact.setMobilePhoneNumber( contactDTO.getMobilePhoneNumber() );
            contact.setMobilePhoneNumber2( contactDTO.getMobilePhoneNumber2() );
            contact.setProfessionalEmail( contactDTO.getProfessionalEmail() );
        }
        contact.setPerson( person );

        return contact;
    }
}
