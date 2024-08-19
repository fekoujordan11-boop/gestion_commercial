package com.jas.erp.produit.DTOS;

import lombok.Data;

@Data
public class ProductDTO {
    private long pro_id;
    private String description;
    private String designation;
    private double currentQuantity;
    private Double unitPrice;
    private Double purchasePrice;
    private Double wholeSalePrice;
    private Double sellingPrice;
    private Long category;

}
