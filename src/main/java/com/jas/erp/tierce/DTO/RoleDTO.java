package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.Person;
import lombok.Data;

import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Data
public class RoleDTO {

    private long id ;
    private Roles role;
    private long role_id;
    private PersonDTO person;
}
