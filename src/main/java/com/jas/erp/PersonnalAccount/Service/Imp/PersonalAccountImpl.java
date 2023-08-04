package com.jas.erp.PersonnalAccount.Service.Imp;

import com.jas.erp.PersonnalAccount.DTO.PersonnalAccountDTO;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Repository.PersonalAccountRepo;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
@AllArgsConstructor
public class PersonalAccountImpl implements PersonalAccountService {

    private final PersonalAccountRepo personalRepo;
    private final RoleRepo roleRepo;

    @Override
    public PersonalAccount create(long id) {
        PersonalAccount pers = new PersonalAccount();
        RolePerson rp = roleRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        pers.setAccountName(rp.getPerson().getName());
//        pers.setCreatorName(personalDTO.getCreatorName());
        pers.setReference(generateAccountRef());
        return personalRepo.save(pers);
    }

    private String generateAccountRef() {
        long lastId;
        if (personalRepo.lastId() == null) {
            lastId = 1;
        } else {
            lastId = personalRepo.lastId() +1;
        }
        String reference = String.format("%05d", lastId);
        return "ACC-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }
}
