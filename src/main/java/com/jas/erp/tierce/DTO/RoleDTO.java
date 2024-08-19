package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.TypePerson;
import lombok.Data;

@Data
public class RoleDTO {

    private long id ;
    private TypePerson role;
    private PersonDTO person;
    private SalesRepresentativesDTO sales;
    private EmployeeDTO job;
//    private CustomerDTO customer;
//    private SupplierDTO supplier;

}
