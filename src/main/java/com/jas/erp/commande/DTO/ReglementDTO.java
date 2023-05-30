package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class ReglementDTO {


    private int pay_id;
    private double pay_amount;
    private Date pay_paymentDate;
    private int pay_supplierAccountRef;
    private String pay_visa;
    private String pay_object;

    private int facture;

}
