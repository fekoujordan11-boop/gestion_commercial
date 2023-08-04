package com.jas.erp.inventory.DTO;


import com.jas.erp.inventory.Enums.StockType;
import lombok.Data;
import java.util.Date;


@Data
public class StocksEntryDTO {

    private Long EN_id;
    private Date SEN_EntryDate;
    private int SN_EntryQuantity;
    private double SN_EntryUnitPrice;
    private int stock_minimum;
    private int stock_maximum;
    private String reference;
    private double SEN_TotalAmount;
    private String SEN_Unit;
    private StockType type;
    private long stock;
    private long products;

}
