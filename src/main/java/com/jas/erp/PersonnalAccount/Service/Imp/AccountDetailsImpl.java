package com.jas.erp.PersonnalAccount.Service.Imp;

import com.jas.erp.PersonnalAccount.DTO.AccountDetailsDTO;
import com.jas.erp.PersonnalAccount.Model.AccountDetails;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Repository.AccountDetailsRepo;
import com.jas.erp.PersonnalAccount.Repository.PersonalAccountRepo;
import com.jas.erp.PersonnalAccount.Service.AccountDetailsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;

@Service
@AllArgsConstructor
public class AccountDetailsImpl implements AccountDetailsService {
    private final AccountDetailsRepo accountRepo;
    private final PersonalAccountRepo personalRepo;
    @Override
    public AccountDetails create(AccountDetailsDTO accountDTO) {
        AccountDetails ad = new AccountDetails();
        ad.setAmount(accountDTO.getAmount());
        ad.setBalance(accountDTO.getBalance());
        ad.setInvoiceNumber(accountDTO.getInvoiceNumber());
        ad.setReportDate(accountDTO.getReportDate());
        ad.setTransactionReason(accountDTO.getTransactionReason());
        ad.setTransactionType(accountDTO.getTransactionType());
        PersonalAccount pers = personalRepo.findById(accountDTO.getPersonalAccount()).orElseThrow(EntityNotFoundException::new);
        ad.setPersonalAccount(pers);
        return accountRepo.save(ad);
    }
}
