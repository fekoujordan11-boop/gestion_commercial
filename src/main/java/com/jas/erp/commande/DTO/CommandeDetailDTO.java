package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class CommandeDetailDTO {


    private int ood_id;
    private double ood_incometaxe;
    private double ood_quantity;
    private String ood_reference;
    private  double ood_unitprice;
    private double ood_totalprice;
    private String ood_productreference;
    private double ood_pretaxtotal;
    private String ood_productdesignation;
    private double ood_valueaddtaxe;
    private double ood_amountaddtaxe;
    private double ood_incomeamount;

    private int commande;
    private Long product;


}
