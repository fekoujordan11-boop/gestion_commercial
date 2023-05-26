package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.Service.PersonService;
import com.jas.erp.tierce.Service.RoleService;
import com.jas.erp.tierce.model.Employee;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RoleImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final PersonService personser;
    private final EmployeeService emservice;



    @Override
    public RolePerson create(RoleDTO roleDTO, PersonDTO personDTO) {
        RolePerson rp = new RolePerson();
        Person per = personser.create(personDTO);
        rp.setPerson(per);
        rp.setRole_id(roleDTO.getRole_id());
        rp.setRole(roleDTO.getRole());
        return roleRepo.save(rp);
    }
}
