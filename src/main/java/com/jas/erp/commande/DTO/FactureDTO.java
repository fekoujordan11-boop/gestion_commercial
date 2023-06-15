package com.jas.erp.commande.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class FactureDTO {

    private int id;
    private double totalAmount;
    private String typeInvoice;
    private double advanceAmount;
    private String customerRef;
    private double lastReceiptCost;
    private LocalDate paymentDeadline;
    private double preTAxtTotal;
    private String reference;
    private Date registeredDate;
    private double remainingAmount;
    private String supplierRef;
    private String totalAmountLetter;
    private String typeOrder;
    private LocalDate validationDate;

    private List<ReglementDTO> reglement = new ArrayList<>();
    private int commande;
}
