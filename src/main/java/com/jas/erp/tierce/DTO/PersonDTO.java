package com.jas.erp.tierce.DTO;


import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

import java.util.Date;

@Data
public class PersonDTO {

    private long id;
    private String  bankAccountNumber;
    private String bankName ;
    private String description;
    private String gender;
    private Date idCardDeliveranceDate;
    private String idCardDumber;
    private Date creationDate;
    private Date lastUpdate;
    private String lastName;
    private String firstName;
    private Statuts status;
    private TypePerson typePerson;

    private CustomerDTO customer;
    private SupplierDTO supplier;
    private SalesRepresentativesDTO sales;
    private EmployeeDTO employee;





}
