package com.jas.erp.PersonnalAccount.Service;

import com.jas.erp.PersonnalAccount.DTO.AccountDetailsDTO;
import com.jas.erp.PersonnalAccount.Model.AccountDetails;

public interface AccountDetailsService {

    AccountDetails create(AccountDetailsDTO accountDTO);
}
