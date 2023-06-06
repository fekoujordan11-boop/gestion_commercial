package com.jas.erp.tierce.DTO;

import com.jas.erp.PersonnalAccount.DTO.PersonnalAccountDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class PersonDTO {

    private long id;
    private String  bankAccountNumber;
    private String bankName ;
    private String con_email;
    private Double con_fixedPhoneNumber;
    private Double con_mobilePhoneNumber;
    private Double con_mobilePhoneNumber2;
    private String professionalEmail;
    private String description;
    private String gender;
    private Date id_cardDeliveranceDate;
    private String idCardDumber;
    private Date creation_date;
    private Date last_update;
    private String name;
    private String pseudo;
    private List<LocationDTO> ares = new ArrayList<>();
    private Statuts statuts;
    private Roles role;
    private SalesRepresentativesDTO sales;
    private EmployeeDTO job;
    private CustomerDTO customer;
    private SupplierDTO supplier;
    private PersonnalAccountDTO personnalAccount;

}
