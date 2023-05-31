package com.jas.erp.commande.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class FactureDTO {

    private int inv_id;
    private double inv_TotalAmount;
    private String inv_TypeInvoice;
    private double inv_AdvanceAmount;
    private String inv_CustomerRef;
    private double inv_LastReceiptCost;
    private LocalDate inv_PaymentDeadline;
    private double inv_PreTAxtTotal;
    private String inv_reference;
    private Date inv_RegisteredDate;
    private double inv_RemainingAmount;
    private String inv_SupplierRef;
    private String inv_TotalAmountLetter;
    private String inv_TypeOrder;
    private LocalDate inv_ValidationDate;

    private List<ReglementDTO> reglement = new ArrayList<>();
    private int commande;
}
