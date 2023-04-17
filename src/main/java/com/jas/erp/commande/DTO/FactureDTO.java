package com.jas.erp.commande.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class FactureDTO {

    private int inv_id;
    private Double inv_totalamount;
    private String inv_typeinvoice;
    private Double inv_advanceamount;
    private String inv_customerref;
    private Double inv_discountamount;
    private Double inv_lastreceiptcost;
    private LocalDate inv_paymentdeadline;
    private Double inv_pretaxttotal;
    private String inv_reference;
    private Date inv_registereddate;
    private Double inv_remainingamount;
    private String inv_supplierref;
    private String inv_totalamountletter;
    private String inv_typeorder;
    private LocalDate inv_validationdate;

    private List<ReglementDTO> reglement = new ArrayList<>();
    private int commande;
}
