package com.jas.erp.inventory.DTO;

import com.jas.erp.inventory.Enums.StockMovementType;
import lombok.Data;

import java.util.Date;

@Data
public class StockRemovalDTO {

    private Long RM_id;
    private Date outputDate;
    private double BS_Price_output;
    private double BS_ask_quantity;
    private double BS_unit_outPut;
    private StockMovementType movementType;
    private long stock;
    private long products;
}
