package com.jas.erp.tierce.Utils;

import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ListCompanyPerson {

    private String raisonSocial;
    private Person person;
}
