package com.jas.erp.inventory.DTO;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class StocksEntryDTO {

    private Long EN_id;
    private Date SEN_EntryDate;
    private int SN_EntryQuantity;
    private double SN_EntryUnitPrice;
    private String reference;
    private double SEN_TotalAmount;
    private String SEN_Unit;
    private long stock;
    private Long products;
}
