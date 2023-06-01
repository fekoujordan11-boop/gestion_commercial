package com.jas.erp.PersonnalAccount.Model;

import java.util.Date;

public class AccountDetails {

    private Long id;
    private double amount;
    private double balance;
    private Date creationDate;
    private Date lastUpdate;
    private String invoiceNumber;
    private Date reportDate;
    private int transactionReason;
    private TransactionType transactionType;
}
