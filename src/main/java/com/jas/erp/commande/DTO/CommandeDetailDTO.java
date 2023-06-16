package com.jas.erp.commande.DTO;

import lombok.Data;

@Data
public class CommandeDetailDTO {

    private int id;
    private double incommodeTAAxe;
    private double quantity;
    private String reference;
    private  double unitPrice;
    private double totalPrice;
    private String productReference;
    private double pretaxTotal;
    private String productDesignation;
    private double valueAddTAxe;
    private double amountAddTAAxe;
    private double incommodeAmount;
    private double discountRates;
    private double discountAmount;

    private int commande;
    private Long product;


}
