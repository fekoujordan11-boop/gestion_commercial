package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.*;
import com.jas.erp.tierce.model.*;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class RolePersonMapperImpl implements RolePersonMapper {

    @Override
    public RolePerson mapToRolePersonDTO(RoleDTO roleDTO) {
        if ( roleDTO == null ) {
            return null;
        }

        RolePerson rolePerson = new RolePerson();

        rolePerson.setId( roleDTO.getId() );
        rolePerson.setRole( roleDTO.getRole() );
        rolePerson.setPerson( personDTOToPerson( roleDTO.getPerson() ) );
        rolePerson.setJob( employeeDTOToEmployee( roleDTO.getJob() ) );
        rolePerson.setSales( salesRepresentativesDTOToSalesRepresentatives( roleDTO.getSales() ) );
        rolePerson.setCustomer( customerDTOToCustomer( roleDTO.getCustomer() ) );
        rolePerson.setSupplier( supplierDTOToSupplier( roleDTO.getSupplier() ) );

        return rolePerson;
    }

    @Override
    public RoleDTO mapToRolePerson(RolePerson rolePerson) {
        if ( rolePerson == null ) {
            return null;
        }

        RoleDTO roleDTO = new RoleDTO();

        roleDTO.setId( rolePerson.getId() );
        roleDTO.setRole( rolePerson.getRole() );
        roleDTO.setPerson( personToPersonDTO( rolePerson.getPerson() ) );
        roleDTO.setSales( salesRepresentativesToSalesRepresentativesDTO( rolePerson.getSales() ) );
        roleDTO.setJob( employeeToEmployeeDTO( rolePerson.getJob() ) );
        roleDTO.setCustomer( customerToCustomerDTO( rolePerson.getCustomer() ) );
        roleDTO.setSupplier( supplierToSupplierDTO( rolePerson.getSupplier() ) );

        return roleDTO;
    }

    protected Person personDTOToPerson(PersonDTO personDTO) {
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
        employee.setService( employeeDTO.getService() );
        employee.setSocialNumber( employeeDTO.getSocialNumber() );

        return employee;
    }

    protected SalesRepresentatives salesRepresentativesDTOToSalesRepresentatives(SalesRepresentativesDTO salesRepresentativesDTO) {
        if ( salesRepresentativesDTO == null ) {
            return null;
        }

        SalesRepresentatives salesRepresentatives = new SalesRepresentatives();

        salesRepresentatives.setId( salesRepresentativesDTO.getId() );
        salesRepresentatives.setCommissionRate( salesRepresentativesDTO.getCommissionRate() );
        salesRepresentatives.setDescription( salesRepresentativesDTO.getDescription() );
        salesRepresentatives.setReference( salesRepresentativesDTO.getReference() );
        salesRepresentatives.setStatus( salesRepresentativesDTO.getStatus() );

        return salesRepresentatives;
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

    protected Customer customerDTOToCustomer(CustomerDTO customerDTO) {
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

    protected Supplier supplierDTOToSupplier(SupplierDTO supplierDTO) {
        if ( supplierDTO == null ) {
            return null;
        }

        Supplier supplier = new Supplier();

        supplier.setId( supplierDTO.getId() );
        supplier.setIsDefault( supplierDTO.getIsDefault() );
        supplier.setStatus( supplierDTO.getStatus() );
        supplier.setMoral_person( moralPersonDTOToMoralPerson( supplierDTO.getMoral_person() ) );

        return supplier;
    }

    protected PersonDTO personToPersonDTO(Person person) {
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

    protected SalesRepresentativesDTO salesRepresentativesToSalesRepresentativesDTO(SalesRepresentatives salesRepresentatives) {
        if ( salesRepresentatives == null ) {
            return null;
        }

        SalesRepresentativesDTO salesRepresentativesDTO = new SalesRepresentativesDTO();

        salesRepresentativesDTO.setId( salesRepresentatives.getId() );
        salesRepresentativesDTO.setCommissionRate( salesRepresentatives.getCommissionRate() );
        salesRepresentativesDTO.setDescription( salesRepresentatives.getDescription() );
        salesRepresentativesDTO.setReference( salesRepresentatives.getReference() );
        salesRepresentativesDTO.setStatus( salesRepresentatives.getStatus() );

        return salesRepresentativesDTO;
    }

    protected EmployeeDTO employeeToEmployeeDTO(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();

        employeeDTO.setId( employee.getId() );
        employeeDTO.setBirthday( employee.getBirthday() );
        employeeDTO.setFunction( employee.getFunction() );
        employeeDTO.setMonthSalary( employee.getMonthSalary() );
        employeeDTO.setNetSalary( employee.getNetSalary() );
        employeeDTO.setService( employee.getService() );
        employeeDTO.setSocialNumber( employee.getSocialNumber() );

        return employeeDTO;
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

    protected CustomerDTO customerToCustomerDTO(Customer customer) {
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

    protected SupplierDTO supplierToSupplierDTO(Supplier supplier) {
        if ( supplier == null ) {
            return null;
        }

        SupplierDTO supplierDTO = new SupplierDTO();

        supplierDTO.setId( supplier.getId() );
        supplierDTO.setIsDefault( supplier.getIsDefault() );
        supplierDTO.setMoral_person( moralPersonToMoralPersonDTO( supplier.getMoral_person() ) );
        supplierDTO.setStatus( supplier.getStatus() );

        return supplierDTO;
    }
}
