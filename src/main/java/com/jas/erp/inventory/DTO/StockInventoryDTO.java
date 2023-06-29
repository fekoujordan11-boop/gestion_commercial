package com.jas.erp.inventory.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class StockInventoryDTO {

    private Long STI_id;
    private String observations;
    private String reference;
    private Date creationDate;
    private Double stockDifference;
    private int inputQuantity;
    private String entrySLIREF;
    private Date lastUpdate;
    private String RemovalSlipId;
}
