package com.jas.erp.PersonnalAccount.DTO;

import com.jas.erp.PersonnalAccount.Enum.TransactionType;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import lombok.Data;

import java.util.Date;

@Data
public class AccountDetailsDTO {

    private Long id;
    private double amount;
    private double balance;
    private String invoiceNumber;
    private Date reportDate;
    private int transactionReason;
    private TransactionType transactionType;

    private Long personalAccount;
}
