package com.jas.erp.inventory.models;

import com.jas.erp.inventory.Enums.StockMovementType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.util.Date;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor

public class StockRemoval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long RM_id;
    private Date outputDate;
    private double BS_amount;
    private double BS_UnitPrice_output;
    private int BS_ask_quantity;
    private int BS_outPut_quantity;
    private String BS_unit_outPut;
    private StockMovementType movementType;
}
