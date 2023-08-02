package com.jas.erp.inventory.DTO;

import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ListeInventaire {

    private long pro_id ;
    private String designation;
    private String reference;
    private int stock_minimum;
    private int stock_maximum;
    private Date outputDate;
    private double BS_Price_output;
    private double BS_ask_quantity;
    private double BS_unit_outPut;
    private Date SEN_EntryDate;
    private int SN_EntryQuantity;
    private double SN_EntryUnitPrice;
    private double SEN_TotalAmount;

}
