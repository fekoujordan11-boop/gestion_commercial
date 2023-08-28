package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public Customer mapToCustomerDTO(CustomerDTO customerDTO) {
        if ( customerDTO == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId( customerDTO.getId() );
        customer.setIsDefault( customerDTO.getIsDefault() );
        customer.setStatus( customerDTO.getStatus() );
        customer.setMoral_person( moralPersonDTOToMoralPerson( customerDTO.getMoral_person() ) );

        return customer;
    }

    @Override
    public CustomerDTO mapToCustomer(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setId( customer.getId() );
        customerDTO.setIsDefault( customer.getIsDefault() );
        customerDTO.setStatus( customer.getStatus() );
        customerDTO.setMoral_person( moralPersonToMoralPersonDTO( customer.getMoral_person() ) );

        return customerDTO;
    }

    protected MoralPerson moralPersonDTOToMoralPerson(MoralPersonDTO moralPersonDTO) {
        if ( moralPersonDTO == null ) {
            return null;
        }

        MoralPerson moralPerson = new MoralPerson();

        moralPerson.setId( moralPersonDTO.getId() );
        moralPerson.setTaxPayerNumber( moralPersonDTO.getTaxPayerNumber() );
        moralPerson.setRaisonSocial( moralPersonDTO.getRaisonSocial() );
        moralPerson.setCreationDate( moralPersonDTO.getCreationDate() );
        moralPerson.setLastUpdateDate( moralPersonDTO.getLastUpdateDate() );
        moralPerson.setLogo( moralPersonDTO.getLogo() );
        moralPerson.setTradeRegister( moralPersonDTO.getTradeRegister() );
        moralPerson.setTva( moralPersonDTO.getTva() );
        moralPerson.setWebsite( moralPersonDTO.getWebsite() );
        moralPerson.setDescription( moralPersonDTO.getDescription() );
        moralPerson.setCompanyCategory( moralPersonDTO.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonDTO.getCompanyType() );
        moralPerson.setRegime( moralPersonDTO.getRegime() );
        moralPerson.setStatus( moralPersonDTO.getStatus() );

        return moralPerson;
    }

    protected MoralPersonDTO moralPersonToMoralPersonDTO(MoralPerson moralPerson) {
        if ( moralPerson == null ) {
            return null;
        }

        MoralPersonDTO moralPersonDTO = new MoralPersonDTO();

        moralPersonDTO.setId( moralPerson.getId() );
        moralPersonDTO.setTaxPayerNumber( moralPerson.getTaxPayerNumber() );
        moralPersonDTO.setRaisonSocial( moralPerson.getRaisonSocial() );
        moralPersonDTO.setCreationDate( moralPerson.getCreationDate() );
        moralPersonDTO.setLastUpdateDate( moralPerson.getLastUpdateDate() );
        moralPersonDTO.setLogo( moralPerson.getLogo() );
        moralPersonDTO.setTradeRegister( moralPerson.getTradeRegister() );
        moralPersonDTO.setTva( moralPerson.getTva() );
        moralPersonDTO.setWebsite( moralPerson.getWebsite() );
        moralPersonDTO.setDescription( moralPerson.getDescription() );
        moralPersonDTO.setCompanyCategory( moralPerson.getCompanyCategory() );
        moralPersonDTO.setCompanyType( moralPerson.getCompanyType() );
        moralPersonDTO.setRegime( moralPerson.getRegime() );
        moralPersonDTO.setStatus( moralPerson.getStatus() );

        return moralPersonDTO;
    }
}
