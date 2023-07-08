package com.jas.erp.tierce.DTO;

import com.jas.erp.PersonnalAccount.DTO.PersonnalAccountDTO;
import com.jas.erp.tierce.Enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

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
