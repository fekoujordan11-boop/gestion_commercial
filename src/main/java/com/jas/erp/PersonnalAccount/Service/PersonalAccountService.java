package com.jas.erp.PersonnalAccount.Service;

import com.jas.erp.PersonnalAccount.DTO.PersonnalAccountDTO;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Repository.PersonalAccountRepo;

public interface PersonalAccountService {

    PersonalAccount create(PersonnalAccountDTO personalDTO);
}
