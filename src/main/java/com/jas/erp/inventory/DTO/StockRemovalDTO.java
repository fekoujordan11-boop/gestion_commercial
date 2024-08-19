package com.jas.erp.inventory.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.inventory.Enums.StockMovementType;
import lombok.Data;

import java.sql.Date;

@Data
public class StockRemovalDTO {

    private Long RM_id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date outputDate;
    private double priceOutput;
    private double bs_ask_quantity;
    private double unitOutPut;
    private StockMovementType movementType;
    private long products;
}
