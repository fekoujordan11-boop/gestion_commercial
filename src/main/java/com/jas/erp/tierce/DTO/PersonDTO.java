package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.model.Location;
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
    private Double con_fixedPhonenumber;
    private Double con_mobilePhoneNumber;
    private Double con_mobilePhoneNumber2;
    private String professionnalEmail;
    private String description;
    private String gender;
    private Date id_cardDelivranceDate;
    private String idCardDumber;
    private Date creation_date;
    private Date last_update;
    private String name;
    private String pseudo;
    private List<LocationDTO> adress = new ArrayList<>();
    private Statuts statuts;
}
