package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Utils.ListeCustomer;
import com.jas.erp.tierce.Utils.ListeEmployee;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Utils.ListeSales;
import com.jas.erp.tierce.Utils.ListeSupplier;
import com.jas.erp.tierce.model.RolePerson;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface RoleService {
    RolePerson create(RoleDTO roleDTO);
    String printPdf(HttpServletResponse response, Roles roles)throws IOException;
    String printCostSupp(HttpServletResponse response, Roles roles, DefaultPerson defaultPerson)throws IOException;
    String printTiers(HttpServletResponse response, long id)throws IOException;
//    List<ListeEmployee> listeEmployee(String tri,String sortBy);
//    List<ListeCustomer> listeCustomer(String tri,String sortBy);
//    List<ListeSales> listeSales(String tri, String sortBy);
//    List<ListeSupplier> listeSupplier(String tri, String sortBy);
//     List<RolePerson> listePerson(Roles roles);



}
