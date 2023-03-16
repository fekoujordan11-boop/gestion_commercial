package com.gestion_commerciale.gestion_commande.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class FactureDTO {

    private int inv_id;
    private Float inv_incometaxe;
    private Float inv_totalamount;
    private String inv_typeinvoice;
    private Float inv_advanceamount;
    private String inv_customerref;
    private Float inv_discountamount;
    private Float inv_discountrate;
    private Float inv_lastreceiptcost;
    private Date inv_paymentdeadline;
    private Float inv_pretaxttotal;
    private String inv_reference;

    private Date inv_registereddate;
    private Float inv_ramainingamount;
    private String inv_supplierref;
    private String inv_totalamountletter;
    private String inv_typeorder;
    private Date inv_validationdate;
    private Float inv_valueaddedtax;
}
