package com.jas.erp.tierce.DTO;


import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;
import javax.persistence.*;

@Data
public class ContactDTO {

    private long contactId;
    private String email;
    private String conFixedPhoneNumber;
    private String mobilePhoneNumber;
    private String mobilePhoneNumber2;
    private String professionalEmail;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;

}
