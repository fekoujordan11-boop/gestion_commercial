package com.jas.erp.tierce.Utils;

import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.Supplier;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ListeSupplier {

    private Roles role;
    private Person person;
    private Supplier supplier;
}
