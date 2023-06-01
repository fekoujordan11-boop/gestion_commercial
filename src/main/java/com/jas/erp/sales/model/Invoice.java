package com.jas.erp.sales.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.sales.Enums.TypeOrder;
import jdk.jfr.Percentage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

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
    private float Advanced_amount;
    private String Customer_ref;
    private float Discount_amount;
    @Percentage
    private float discount_rate;
    private float income_tax;
    @CreationTimestamp
    private Date paymentDeadLine;
    private float preTaxTotal;
    private String inv_reference;
    private float remaining_amount;
   // private String supplierRef;
    private double total_amount;
    private String total_amount_letter;
    @Enumerated(EnumType.STRING)
    private TypeOrder typeOrder;
    @CreationTimestamp
    private Date validation_Date;
    private double valueAddedTax;
    @OneToOne(mappedBy = "invoice")
    @JsonManagedReference
    private Commande command;
//
//    @OneToOne
//    @JsonManagedReference
//    private Payment payment;

    @Override
    public String toString() {
        return "Invoice{" +
                "Inv_id=" + Inv_id +
                ", Advanced_amount=" + Advanced_amount +
                ", Customer_ref='" + Customer_ref + '\'' +
                ", Discount_amount=" + Discount_amount +
                ", discount_rate=" + discount_rate +
                ", income_tax=" + income_tax +
                ", paymentDeadLine=" + paymentDeadLine +
                ", preTaxTotal=" + preTaxTotal +
                ", inv_reference='" + inv_reference + '\'' +
                ", remaining_amount=" + remaining_amount +
                ", total_amount=" + total_amount +
                ", total_amount_letter='" + total_amount_letter + '\'' +
                ", typeOrder=" + typeOrder +
                ", validation_Date=" + validation_Date +
                ", valueAddedTax=" + valueAddedTax +
                ", command=" + command +
                '}';
    }
}
