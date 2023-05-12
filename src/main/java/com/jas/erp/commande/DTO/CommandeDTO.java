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
    private double ord_totaltaxe;
    private double ord_totaladdtaxe;
    private int ord_idcustomer;
    private  double ord_pretaxamount;
    private double ord_totalincome;
    private String ord_totalamountletter;
    private String ord_typeorder;
    private int ord_idsupplier;
    private Date ord_deliverydatedesired;
    private String ord_ordercategory;

    private List<CommandeDetailDTO> commandedetails = new ArrayList<>();
}
