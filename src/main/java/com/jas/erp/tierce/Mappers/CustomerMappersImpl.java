package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.CustomerResponse;
import com.jas.erp.tierce.Response.CustomerResponseUpdate;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;
import java.sql.Date;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class CustomerMappersImpl implements CustomerMappers {

    @Override
    public Customer mapToDTO(CustomerDTO customerDTO) {
        if ( customerDTO == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId( customerDTO.getId() );
        customer.setIsDefault( customerDTO.getIsDefault() );
        customer.setStatus( customerDTO.getStatus() );
        customer.setMoralPerson( moralPersonDTOToMoralPerson( customerDTO.getMoralPerson() ) );

        return customer;
    }

    @Override
    public CustomerResponseUpdate mapToEntityUpdate(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerResponseUpdate customerResponseUpdate = new CustomerResponseUpdate();

        if ( customer.getId() != null ) {
            customerResponseUpdate.setId( customer.getId() );
        }
        customerResponseUpdate.setIsDefault( customer.getIsDefault() );
        customerResponseUpdate.setStatus( customer.getStatus() );

        return customerResponseUpdate;
    }

    @Override
    public CustomerResponse mapToEntity(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerResponse customerResponse = new CustomerResponse();

        if ( customer.getId() != null ) {
            customerResponse.setId( customer.getId() );
        }
        customerResponse.setIsDefault( customer.getIsDefault() );
        customerResponse.setStatus( customer.getStatus() );

        return customerResponse;
    }

    @Override
    public Customer mapToUpdate(CustomerDTO customerDTO, Customer customer) {
        if ( customerDTO == null ) {
            return customer;
        }

        customer.setIsDefault( customerDTO.getIsDefault() );
        if ( customerDTO.getMoralPerson() != null ) {
            if ( customer.getMoralPerson() == null ) {
                customer.setMoralPerson( new MoralPerson() );
            }
            moralPersonDTOToMoralPerson1( customerDTO.getMoralPerson(), customer.getMoralPerson() );
        }
        else {
            customer.setMoralPerson( null );
        }

        return customer;
    }

    protected MoralPerson moralPersonDTOToMoralPerson(MoralPersonDTO moralPersonDTO) {
        if ( moralPersonDTO == null ) {
            return null;
        }

        MoralPerson moralPerson = new MoralPerson();

        moralPerson.setId( moralPersonDTO.getId() );
        moralPerson.setTaxPayerNumber( moralPersonDTO.getTaxPayerNumber() );
        moralPerson.setSocialReason( moralPersonDTO.getSocialReason() );
        if ( moralPersonDTO.getCreationDate() != null ) {
            moralPerson.setCreationDate( new Date( moralPersonDTO.getCreationDate().getTime() ) );
        }
        if ( moralPersonDTO.getLastUpdateDate() != null ) {
            moralPerson.setLastUpdateDate( new Date( moralPersonDTO.getLastUpdateDate().getTime() ) );
        }
        moralPerson.setLogo( moralPersonDTO.getLogo() );
        moralPerson.setNui( moralPersonDTO.getNui() );
        moralPerson.setTradeRegister( moralPersonDTO.getTradeRegister() );
        moralPerson.setTva( moralPersonDTO.getTva() );
        moralPerson.setWebsite( moralPersonDTO.getWebsite() );
        moralPerson.setDescription( moralPersonDTO.getDescription() );
        moralPerson.setDevise( moralPersonDTO.getDevise() );
        moralPerson.setCompanyCategory( moralPersonDTO.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonDTO.getCompanyType() );
        moralPerson.setRegime( moralPersonDTO.getRegime() );

        return moralPerson;
    }

    protected void moralPersonDTOToMoralPerson1(MoralPersonDTO moralPersonDTO, MoralPerson mappingTarget) {
        if ( moralPersonDTO == null ) {
            return;
        }

        mappingTarget.setId( moralPersonDTO.getId() );
        mappingTarget.setTaxPayerNumber( moralPersonDTO.getTaxPayerNumber() );
        mappingTarget.setSocialReason( moralPersonDTO.getSocialReason() );
        if ( moralPersonDTO.getCreationDate() != null ) {
            mappingTarget.setCreationDate( new Date( moralPersonDTO.getCreationDate().getTime() ) );
        }
        else {
            mappingTarget.setCreationDate( null );
        }
        if ( moralPersonDTO.getLastUpdateDate() != null ) {
            mappingTarget.setLastUpdateDate( new Date( moralPersonDTO.getLastUpdateDate().getTime() ) );
        }
        else {
            mappingTarget.setLastUpdateDate( null );
        }
        mappingTarget.setLogo( moralPersonDTO.getLogo() );
        mappingTarget.setNui( moralPersonDTO.getNui() );
        mappingTarget.setTradeRegister( moralPersonDTO.getTradeRegister() );
        mappingTarget.setTva( moralPersonDTO.getTva() );
        mappingTarget.setWebsite( moralPersonDTO.getWebsite() );
        mappingTarget.setDescription( moralPersonDTO.getDescription() );
        mappingTarget.setDevise( moralPersonDTO.getDevise() );
        mappingTarget.setCompanyCategory( moralPersonDTO.getCompanyCategory() );
        mappingTarget.setCompanyType( moralPersonDTO.getCompanyType() );
        mappingTarget.setRegime( moralPersonDTO.getRegime() );
    }
}
