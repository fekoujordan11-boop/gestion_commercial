package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.Service.PersonService;
import com.jas.erp.tierce.Service.RoleService;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.Employee;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.RolePerson;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RoleImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final PersonService personSer;
    private final EmployeeService emService;
    private final SalesRepresentativesService spService;



    @Override
    public RolePerson create(RoleDTO roleDTO) {
        RolePerson rp = new RolePerson();
        Person per = personSer.create(roleDTO.getPerson());
        rp.setPerson(per);
        rp.setRole_id(roleDTO.getRole_id());

        switch (roleDTO.getRole()) {
            case EMPLOYEE -> {
               Employee em = emService.create(roleDTO.getJob());
                rp.setJob(em);
            }
            case SALESREPRESENTATIVE -> {
                SalesRepresentatives sp = spService.create(roleDTO.getSales());
                rp.setSales(sp);
            }
        }
        rp.setRole(roleDTO.getRole());
        return roleRepo.save(rp);
    }
}
