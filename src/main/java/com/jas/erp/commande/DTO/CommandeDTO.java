package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class CommandeDTO {

    private int ord_id;
    private Date ord_createdate;
    private Date ord_updatedate;
    private String ord_object;
    private String ord_reference;
    private Double ord_totaltaxe;
    private int ord_idcustomer;
    private  Double ord_pretaxamount;
    private String ord_totalamountletter;
    private Double ord_totaldiscount;
    private String ord_typeorder;
    private Double ord_discountrates;
    private int ord_idsupplier;
    private Date ord_deliverydatedesired;
    private String ord_ordercategory;
    private Double ord_valueaddtaxe;

    private List<CommandeDetailDTO> commandedetails = new ArrayList<>();
}
