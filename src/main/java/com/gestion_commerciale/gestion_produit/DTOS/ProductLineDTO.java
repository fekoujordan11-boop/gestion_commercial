package com.gestion_commerciale.gestion_produit.DTOS;

import lombok.Data;

@Data
public class ProductLineDTO {
    private long line_id;
   // private Date deliveryDate;
    private int number;
    private int quantity;
    private String supplier;
}
