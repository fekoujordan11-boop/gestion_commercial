package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RoleImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final PersonService personSer;
    private final EmployeeService emService;
    private final SalesRepresentativesService spService;
    private final SupplierService supService;
    private final CustomerService cusService;
    private final PersonalAccountService personalService;

    @Override
    public RolePerson create(RoleDTO roleDTO) {
        RolePerson rp = new RolePerson();
        Person per = personSer.create(roleDTO.getPerson());
        rp.setPerson(per);
        rp.setRole(roleDTO.getRole());
        switch (roleDTO.getRole()) {
            case EMPLOYEE -> {
               Employee em = emService.create(roleDTO.getJob());
                rp.setJob(em);
            }
            case SALESREPRESENTATIVE -> {
                SalesRepresentatives sp = spService.create(roleDTO.getSales());
                rp.setSales(sp);
            }
             case SUPPLIER -> {
                Supplier sup = supService.create(roleDTO.getSupplier());
                rp.setSupplier(sup);
            }
             case CUSTOMER -> {
                Customer cus = cusService.create(roleDTO.getCustomer());
                rp.setCustomer(cus);
            }
            default -> throw new IllegalStateException("Unexpected value: " + roleDTO.getRole());
        }
        PersonalAccount pers = personalService.create(roleDTO.getPersonnalAccount());
        rp.setPersonalAccount(pers);
        return roleRepo.save(rp);
    }
}
