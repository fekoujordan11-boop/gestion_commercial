package com.jas.erp.tierce.DTO;


import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.model.Person;
import lombok.Data;
import javax.persistence.*;

@Data
public class ContactDTO {

    private long id;
    private String conEmail;
    private String conFixedPhoneNumber;
    private String conMobilePhoneNumber;
    private String conMobilePhoneNumber2;
    private String professionalEmail;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;
    private Person userId;
}
