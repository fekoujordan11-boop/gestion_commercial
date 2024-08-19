package com.jas.erp.inventory.DTO;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.inventory.Enums.StockType;
import lombok.Data;
import java.sql.Date;


@Data
public class StocksEntryDTO {

    private Long EN_id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date entryDate;
    private int sn_EntryQuantity;
    private double entryUnitPrice;
    private int stockMinimum;
    private int stockMaximum;
    private String reference;
    private double totalAmount;
    private String unit;
    private StockType type;

    private Long products;

}
