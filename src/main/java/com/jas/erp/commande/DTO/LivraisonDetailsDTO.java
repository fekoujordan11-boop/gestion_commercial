package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class LivraisonDetailsDTO {

    private int dld_id;
    private String dld_productDesignation;
    private String dld_productReference;
    private double dld_quantityOrder;
    private double dld_quantitatively;
    private double dld_quantityRemain;
    private String dld_inorder;
    private String dld_unitSupply;


    private int livraison;
    private Long prod;

}
