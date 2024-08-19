package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.model.RolePerson;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface RoleService {

    RolePerson create(RoleDTO roleDTO);
    void printPdf(HttpServletResponse response, TypePerson typePerson)throws IOException;
//    void printCostSupp(HttpServletResponse response, Roles roles, DefaultPerson defaultPerson)throws IOException;
//    void printTiers(HttpServletResponse response, long id)throws IOException;
//    List<Object> listePerson(Roles roles);
    List<RolePerson> listeAllByPerson();
}
