package com.jas.erp.produit.responses;

import lombok.Data;
//TODO modify attributes

@Data
public class ProductResponse {

    private long pro_id ;
    private String description;
    private String designation;
    private double currentQuantity;
    private String mark;
    private boolean perishable;
    private int state;
    private float minimumThreshold;
    private Double unitPrice;
    private String reference;
    private Long category;
    private Long level;
    private Long unit;
    private Long productLine;
    private Long media;
    private Long inventory;
}
