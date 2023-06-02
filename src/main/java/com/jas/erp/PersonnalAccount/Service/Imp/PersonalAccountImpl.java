package com.jas.erp.PersonnalAccount.Service.Imp;

import com.jas.erp.PersonnalAccount.DTO.PersonnalAccountDTO;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Repository.PersonalAccountRepo;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

@Service
@AllArgsConstructor
public class PersonalAccountImpl implements PersonalAccountService {

    private final PersonalAccountRepo personalRepo;

    @Override
    public PersonalAccount create(PersonnalAccountDTO personalDTO) {
        PersonalAccount pers = new PersonalAccount();
        pers.setAccountName(pers.getAccountName());
        pers.setAccountName(personalDTO.getAccountName());
        pers.setCreatorName(personalDTO.getCreatorName());
        pers.setCurrentBalance(personalDTO.getCurrentBalance());
        pers.setInitialBalance(personalDTO.getInitialBalance());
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
