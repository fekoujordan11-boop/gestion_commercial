package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.model.RolePerson;

public interface RoleService {
    RolePerson create(RoleDTO roleDTO, PersonDTO personDTO);
}
