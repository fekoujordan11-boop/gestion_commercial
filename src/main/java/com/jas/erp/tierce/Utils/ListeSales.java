package com.jas.erp.tierce.Utils;

import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ListeSales {

    private TypePerson role;
    private Person person;
    private SalesRepresentatives sales;
}
