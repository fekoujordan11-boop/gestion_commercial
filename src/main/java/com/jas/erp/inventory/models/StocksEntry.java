package com.jas.erp.inventory.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class StocksEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long EN_id;
    private double SEN_amount;
    private Date SEN_EntryDate;
    private int SN_EntryQuantity;
    private double SN_EntryUnitPrice;
    private String reference;
    private double SEN_TotalAmount;
    private String SEN_Unit;

}
