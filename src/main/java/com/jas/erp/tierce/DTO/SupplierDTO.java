package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

@Data
public class SupplierDTO {

    private long id ;
    private DefaultPerson isDefault;
    private MoralPersonDTO moral_person;
    private Statuts statuts;

}
