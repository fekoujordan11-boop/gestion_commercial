package com.jas.erp.inventory.DTO;

import com.jas.erp.inventory.Enums.StockType;
import com.jas.erp.magasin.Entity.Magasin;
import lombok.Data;
import java.util.Date;

@Data
public class StockDTO {

    private Long STK_id;
//    private StockType type;
    private int magasin;
//    private int alert;
//    private double maximumThreshold;
//    private double minimumThreshold;
//    private boolean perishable;
//    private Date perishableDate;

}
