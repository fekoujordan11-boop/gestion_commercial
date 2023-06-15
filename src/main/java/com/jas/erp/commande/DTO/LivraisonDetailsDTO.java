package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class LivraisonDetailsDTO {

    private int id;
    private String productDesignation;
    private String productReference;
    private double quantityOrder;
    private double quantitatively;
    private double quantityRemain;
    private String inorder;
    private String unitSupply;


    private int livraison;
    private Long prod;

}
