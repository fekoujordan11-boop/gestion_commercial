package com.gestion_commerciale.gestion_commande.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class CommandeDTO {

    private int ord_id;
    private int ord_amount;
    private Date ord_createdate;
    private Date ord_updatedate;
    private String ord_object;
    private String ord_reference;
    private int ord_totaltaxe;
    private int ord_idcustomer;
    private  int ord_pretaxamount;
    private String ord_totalamountletter;
    private Float ord_totaldiscount;
    private String ord_typeorder;
    private Float ord_discountrates;
    private int ord_idsupplier;
    private Date ord_deliverydatedesired;
    private String ord_ordercategory;
}
