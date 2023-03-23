package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class LivraisonDetailsDTO {

    private int dld_id;
    private String dld_productdesignation;
    private int dld_productreference;
    private double dld_quantityorder;
    private double dld_quantitysupply;
    private Double dld_quantityremain;
    private String dld_unitorder;
    private String dld_unitsupply;

}
