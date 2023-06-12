package com.jas.erp.tierce.Utils;

import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.Person;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ListeCustomer {

    private Roles role;
    private Person person;
    private Customer customer;
}
