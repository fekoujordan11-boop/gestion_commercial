package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class CommandeDetailDTO {


    private int ood_id;
    private double ood_incomeTAxe;
    private double ood_quantity;
    private String ood_reference;
    private  double ood_unitPrice;
    private double ood_TotalPrice;
    private String ood_productReference;
    private double ood_pretaxTotal;
    private String ood_productDesignation;
    private double ood_valueAddTAxe;
    private double ood_amountAddTAxe;
    private double ood_incomeAmount;

    private int commande;
    private Long product;


}
