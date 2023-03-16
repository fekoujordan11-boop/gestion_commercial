package com.gestion_commerciale.gestion_commande.DTO;

import lombok.Data;

@Data
public class CommandeDetailDTO {

    private int ood_id;
    private int ood_incometaxe;
    private Float ood_quantity;
    private String ood_reference;
    private  Float ood_unitprice;
    private Float ood_totalprice;
    private int ood_productreference;
    private Float ood_pretaxtotal;
    private Float ood_discountrate;
    private String ood_productdesignation;
    private Float ood_valueaddtaxe;
    private Float ood_discountamount;


}
