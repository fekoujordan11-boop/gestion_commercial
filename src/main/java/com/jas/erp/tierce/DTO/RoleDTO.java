package com.jas.erp.tierce.DTO;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jas.erp.PersonnalAccount.DTO.PersonnalAccountDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.Employee;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.Data;

import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Data
public class RoleDTO {

    private long id ;
    private Roles role;
    private PersonDTO person;
    private SalesRepresentativesDTO sales;
    private EmployeeDTO job;
    private CustomerDTO customer;
    private SupplierDTO supplier;
    private PersonnalAccountDTO personnalAccount;
}
