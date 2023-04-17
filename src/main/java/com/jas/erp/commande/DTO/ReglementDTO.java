package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class ReglementDTO {


    private int pay_id;
    private Double pay_amount;
    private Date pay_paymentdate;
    private int pay_supplieraccountref;
    private String pay_visa;
    private String pay_object;

    private int facture;

}
