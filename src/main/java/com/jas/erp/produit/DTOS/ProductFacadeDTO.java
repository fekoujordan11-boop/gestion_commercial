package com.jas.erp.produit.DTOS;

import com.jas.erp.produit.Models.Unit;
import lombok.Data;

@Data
public class ProductFacadeDTO {
    private long pro_id;
    private int stock_minimum;
    private String description;
    private String designation;
    private double currentQuantity;
    private Double unitPrice;
    private Double purchasePrice;
    private Double wholeSalePrice;
    private Double sellingPrice;
    private Long category;
    private ProductStatus productStatus;
    private Long unit;

}
