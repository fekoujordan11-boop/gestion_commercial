package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.RolePerson;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface RoleService {
    RolePerson create(RoleDTO roleDTO);
    String printPdf(HttpServletResponse response, Roles roles)throws IOException;
    String printTiers(HttpServletResponse response, long id)throws IOException;
}
