package com.jas.erp.sales.model;

import com.jas.erp.sales.Enums.TypeOrder;
import jdk.jfr.Percentage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Inv_id;
    private String Invoice_type;
    private float Advanced_amount;
    private String Customer_ref;
    private float Discount_amount;
    @Percentage
    private float discount_rate;
    private float income_tax;
    private float lastReceiptCost;
    private Date paymentDeadLine;
    private float preTaxTotal;
    private String inv_reference;
    private Date registeredDate;
    private float remaining_amount;
    private String supplierRef;
    private float total_amount;
    private String total_amount_letter;
    @Enumerated(EnumType.STRING)
    private TypeOrder typeOrder;
    private Date validation_Date;
    private float valueAddedTax;

    @Override
    public String toString() {
        return "Invoice{" +
                "Inv_id=" + Inv_id +
                ", Invoice_type='" + Invoice_type + '\'' +
                ", Advanced_amount=" + Advanced_amount +
                ", Customer_ref='" + Customer_ref + '\'' +
                ", Discount_amount=" + Discount_amount +
                ", discount_rate=" + discount_rate +
                ", income_tax=" + income_tax +
                ", lastReceiptCost=" + lastReceiptCost +
                ", paymentDeadLine=" + paymentDeadLine +
                ", preTaxTotal=" + preTaxTotal +
                ", inv_reference='" + inv_reference + '\'' +
                ", registeredDate=" + registeredDate +
                ", remaining_amount=" + remaining_amount +
                ", supplierRef='" + supplierRef + '\'' +
                ", total_amount=" + total_amount +
                ", total_amount_letter='" + total_amount_letter + '\'' +
                ", typeOrder=" + typeOrder +
                ", validation_Date=" + validation_Date +
                ", valueAddedTax=" + valueAddedTax +
                '}';
    }
}
