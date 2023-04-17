package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class CommandeDetailDTO {


    private int ood_id;
    private Double ood_incometaxe;
    private Double ood_quantity;
    private String ood_reference;
    private  Double ood_unitprice;
    private String ood_productreference;
    private Double ood_pretaxtotal;
    private String ood_productdesignation;

    private int commande;
    private Long product;


}
