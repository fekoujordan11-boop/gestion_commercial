package com.jas.erp.tierce.DTO;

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
    private String description;
    private String gender;
    private Date id_cardDeliveranceDate;
    private String idCardDumber;
    private Date creation_date;
    private Date last_update;
    private String name;
    private String prenoms;
    private Statuts statuts;

}
