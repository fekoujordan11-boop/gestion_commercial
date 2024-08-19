package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.Response.PersonResponse;
import com.jas.erp.tierce.Response.PersonUpdateResponse;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.Employee;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.SalesRepresentatives;
import com.jas.erp.tierce.model.Supplier;
import java.sql.Date;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class PersonMappersImpl implements PersonMappers {

    @Override
    public Person mapToEntity(PersonDTO personDTO) {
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
        person.setCreationDate( personDTO.getCreationDate() );
        person.setLastUpdate( personDTO.getLastUpdate() );
        person.setLastName( personDTO.getLastName() );
        person.setFirstName( personDTO.getFirstName() );
        person.setStatus( personDTO.getStatus() );
        person.setTypePerson( personDTO.getTypePerson() );
        person.setCustomer( customerDTOToCustomer( personDTO.getCustomer() ) );
        person.setSales( salesRepresentativesDTOToSalesRepresentatives( personDTO.getSales() ) );
        person.setEmployee( employeeDTOToEmployee( personDTO.getEmployee() ) );
        person.setSupplier( supplierDTOToSupplier( personDTO.getSupplier() ) );

        return person;
    }

    @Override
    public Person mapToUpdate(PersonDTO personDTO, Person person) {
        if ( personDTO == null ) {
            return person;
        }

        person.setBankAccountNumber( personDTO.getBankAccountNumber() );
        person.setBankName( personDTO.getBankName() );
        person.setDescription( personDTO.getDescription() );
        person.setGender( personDTO.getGender() );
        person.setIdCardDumber( personDTO.getIdCardDumber() );
        person.setLastUpdate( personDTO.getLastUpdate() );
        person.setLastName( personDTO.getLastName() );
        person.setFirstName( personDTO.getFirstName() );
        if ( personDTO.getCustomer() != null ) {
            if ( person.getCustomer() == null ) {
                person.setCustomer( new Customer() );
            }
            customerDTOToCustomer1( personDTO.getCustomer(), person.getCustomer() );
        }
        else {
            person.setCustomer( null );
        }
        if ( personDTO.getSales() != null ) {
            if ( person.getSales() == null ) {
                person.setSales( new SalesRepresentatives() );
            }
            salesRepresentativesDTOToSalesRepresentatives1( personDTO.getSales(), person.getSales() );
        }
        else {
            person.setSales( null );
        }
        if ( personDTO.getEmployee() != null ) {
            if ( person.getEmployee() == null ) {
                person.setEmployee( new Employee() );
            }
            employeeDTOToEmployee1( personDTO.getEmployee(), person.getEmployee() );
        }
        else {
            person.setEmployee( null );
        }
        if ( personDTO.getSupplier() != null ) {
            if ( person.getSupplier() == null ) {
                person.setSupplier( new Supplier() );
            }
            supplierDTOToSupplier1( personDTO.getSupplier(), person.getSupplier() );
        }
        else {
            person.setSupplier( null );
        }

        return person;
    }

    @Override
    public PersonResponse mapToDTO(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonResponse personResponse = new PersonResponse();

        personResponse.setBankAccountNumber( person.getBankAccountNumber() );
        personResponse.setBankName( person.getBankName() );
        personResponse.setDescription( person.getDescription() );
        personResponse.setGender( person.getGender() );
        personResponse.setIdCardDumber( person.getIdCardDumber() );
        personResponse.setCreationDate( person.getCreationDate() );
        personResponse.setLastUpdate( person.getLastUpdate() );
        personResponse.setLastName( person.getLastName() );
        personResponse.setFirstName( person.getFirstName() );
        personResponse.setStatus( person.getStatus() );
        personResponse.setTypePerson( person.getTypePerson() );
        personResponse.setCustomer( person.getCustomer() );
        personResponse.setSales( person.getSales() );
        personResponse.setEmployee( person.getEmployee() );
        personResponse.setSupplier( person.getSupplier() );

        return personResponse;
    }

    @Override
    public PersonUpdateResponse mapToResponse(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonUpdateResponse personUpdateResponse = new PersonUpdateResponse();

        personUpdateResponse.setId( person.getId() );
        personUpdateResponse.setBankAccountNumber( person.getBankAccountNumber() );
        personUpdateResponse.setBankName( person.getBankName() );
        personUpdateResponse.setDescription( person.getDescription() );
        personUpdateResponse.setGender( person.getGender() );
        personUpdateResponse.setIdCardDumber( person.getIdCardDumber() );
        personUpdateResponse.setCreationDate( person.getCreationDate() );
        personUpdateResponse.setLastUpdate( person.getLastUpdate() );
        personUpdateResponse.setLastName( person.getLastName() );
        personUpdateResponse.setFirstName( person.getFirstName() );
        personUpdateResponse.setStatus( person.getStatus() );

        return personUpdateResponse;
    }

    @Override
    public PersonResponse mapToGetById(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonResponse personResponse = new PersonResponse();

        personResponse.setBankAccountNumber( person.getBankAccountNumber() );
        personResponse.setBankName( person.getBankName() );
        personResponse.setDescription( person.getDescription() );
        personResponse.setGender( person.getGender() );
        personResponse.setIdCardDumber( person.getIdCardDumber() );
        personResponse.setCreationDate( person.getCreationDate() );
        personResponse.setLastUpdate( person.getLastUpdate() );
        personResponse.setLastName( person.getLastName() );
        personResponse.setFirstName( person.getFirstName() );
        personResponse.setStatus( person.getStatus() );
        personResponse.setTypePerson( person.getTypePerson() );
        personResponse.setCustomer( person.getCustomer() );
        personResponse.setSales( person.getSales() );
        personResponse.setEmployee( person.getEmployee() );
        personResponse.setSupplier( person.getSupplier() );

        return personResponse;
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

    protected Customer customerDTOToCustomer(CustomerDTO customerDTO) {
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

    protected SalesRepresentatives salesRepresentativesDTOToSalesRepresentatives(SalesRepresentativesDTO salesRepresentativesDTO) {
        if ( salesRepresentativesDTO == null ) {
            return null;
        }

        SalesRepresentatives salesRepresentatives = new SalesRepresentatives();

        salesRepresentatives.setId( salesRepresentativesDTO.getId() );
        salesRepresentatives.setCommissionRate( salesRepresentativesDTO.getCommissionRate() );
        salesRepresentatives.setDescription( salesRepresentativesDTO.getDescription() );
        salesRepresentatives.setIdCardFile( salesRepresentativesDTO.getIdCardFile() );
        salesRepresentatives.setStatus( salesRepresentativesDTO.getStatus() );

        return salesRepresentatives;
    }

    protected Employee employeeDTOToEmployee(EmployeeDTO employeeDTO) {
        if ( employeeDTO == null ) {
            return null;
        }

        Employee employee = new Employee();

        employee.setId( employeeDTO.getId() );
        employee.setBirthday( employeeDTO.getBirthday() );
        employee.setFunction( employeeDTO.getFunction() );
        employee.setMonthSalary( employeeDTO.getMonthSalary() );
        employee.setNetSalary( employeeDTO.getNetSalary() );
        employee.setQuality( employeeDTO.getQuality() );
        employee.setService( employeeDTO.getService() );
        employee.setSocialNumber( employeeDTO.getSocialNumber() );
        employee.setStatus( employeeDTO.getStatus() );

        return employee;
    }

    protected Supplier supplierDTOToSupplier(SupplierDTO supplierDTO) {
        if ( supplierDTO == null ) {
            return null;
        }

        Supplier supplier = new Supplier();

        supplier.setId( supplierDTO.getId() );
        supplier.setIsDefault( supplierDTO.getIsDefault() );
        supplier.setStatus( supplierDTO.getStatus() );
        supplier.setMoralPerson( moralPersonDTOToMoralPerson( supplierDTO.getMoralPerson() ) );

        return supplier;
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

    protected void customerDTOToCustomer1(CustomerDTO customerDTO, Customer mappingTarget) {
        if ( customerDTO == null ) {
            return;
        }

        mappingTarget.setId( customerDTO.getId() );
        mappingTarget.setIsDefault( customerDTO.getIsDefault() );
        mappingTarget.setStatus( customerDTO.getStatus() );
        if ( customerDTO.getMoralPerson() != null ) {
            if ( mappingTarget.getMoralPerson() == null ) {
                mappingTarget.setMoralPerson( new MoralPerson() );
            }
            moralPersonDTOToMoralPerson1( customerDTO.getMoralPerson(), mappingTarget.getMoralPerson() );
        }
        else {
            mappingTarget.setMoralPerson( null );
        }
    }

    protected void salesRepresentativesDTOToSalesRepresentatives1(SalesRepresentativesDTO salesRepresentativesDTO, SalesRepresentatives mappingTarget) {
        if ( salesRepresentativesDTO == null ) {
            return;
        }

        mappingTarget.setId( salesRepresentativesDTO.getId() );
        mappingTarget.setCommissionRate( salesRepresentativesDTO.getCommissionRate() );
        mappingTarget.setDescription( salesRepresentativesDTO.getDescription() );
        mappingTarget.setIdCardFile( salesRepresentativesDTO.getIdCardFile() );
        mappingTarget.setStatus( salesRepresentativesDTO.getStatus() );
    }

    protected void employeeDTOToEmployee1(EmployeeDTO employeeDTO, Employee mappingTarget) {
        if ( employeeDTO == null ) {
            return;
        }

        mappingTarget.setId( employeeDTO.getId() );
        mappingTarget.setBirthday( employeeDTO.getBirthday() );
        mappingTarget.setFunction( employeeDTO.getFunction() );
        mappingTarget.setMonthSalary( employeeDTO.getMonthSalary() );
        mappingTarget.setNetSalary( employeeDTO.getNetSalary() );
        mappingTarget.setQuality( employeeDTO.getQuality() );
        mappingTarget.setService( employeeDTO.getService() );
        mappingTarget.setSocialNumber( employeeDTO.getSocialNumber() );
        mappingTarget.setStatus( employeeDTO.getStatus() );
    }

    protected void supplierDTOToSupplier1(SupplierDTO supplierDTO, Supplier mappingTarget) {
        if ( supplierDTO == null ) {
            return;
        }

        mappingTarget.setId( supplierDTO.getId() );
        mappingTarget.setIsDefault( supplierDTO.getIsDefault() );
        mappingTarget.setStatus( supplierDTO.getStatus() );
        if ( supplierDTO.getMoralPerson() != null ) {
            if ( mappingTarget.getMoralPerson() == null ) {
                mappingTarget.setMoralPerson( new MoralPerson() );
            }
            moralPersonDTOToMoralPerson1( supplierDTO.getMoralPerson(), mappingTarget.getMoralPerson() );
        }
        else {
            mappingTarget.setMoralPerson( null );
        }
    }
}
