package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class ReglementDTO {


    private int id;
    private double amount;
    private Date paymentDate;
    private int supplierAccountRef;
    private String visa;
    private String object;

    private int facture;

}
