package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.Data;

@Data
public class CustomerDTO {

    private long id ;
    private DefaultPerson isDefault;
    private Statuts status;
    private MoralPersonDTO moralPerson;
}
