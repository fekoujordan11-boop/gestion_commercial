package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

@Data
public class CustomerDTO {
    private long id ;
    private DefaultPerson isDefault;
    private Statuts statuts;
    private MoralPersonDTO moral_person;
}
