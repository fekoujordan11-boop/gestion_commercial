package com.jas.erp.inventory.DTO;

import com.jas.erp.produit.Models.Product;
import lombok.Data;

import java.util.Date;

@Data
public class StockInventoryDTO {

    private Long STI_id;
    private String observations;
    private String reference;
    private Date creationDate;
    private Double stockDifference;
//    private int inputQuantity;
//    private String entrySLIREF;
    private Date lastUpdate;
//    private double RemovalSlipId;
    private long products;
}
