package com.jas.erp.inventory.DTO;

import com.jas.erp.inventory.Enums.StockType;
import lombok.Data;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

@Data
public class StockDTO {

    private Long STK_id;
    //    private String designation;
//    private double maximumThreshold;
//    private String minimumThreshold;
//    private String observation;
//    private boolean perishable;
//    private Date perishableDate;
//    private double quantity;
//    private String reference;
    @Enumerated(value = EnumType.STRING)
    private StockType type;
//    private String unit;
//    private double unitPrice;
}
