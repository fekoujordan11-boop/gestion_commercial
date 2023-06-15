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
import javax.validation.constraints.Future;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
    private double Discount_amount;
    private double discount_rate;
    private float income_tax;
//    private double lastReceiptCost;
    @Future(message = "La date limite de paiement doit être une date future")
    private Date paymentDeadLine;
    private String inv_reference;
    @CreationTimestamp
    private Date registeredDate;
    private double remaining_amount;
    private String remaining_amount_letter;
//    private String supplierRef;
    private double total_amount;
    private String total_amount_letter;
    @Enumerated(EnumType.STRING)
    private TypeOrder typeOrder;
    private Date validation_Date;
    private double valueAddedTax;

    @OneToOne
    private Commande command;

    @OneToMany(mappedBy = "invoice")
    @JsonManagedReference
    private List<Payment> payments = new ArrayList<>();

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
//                ", lastReceiptCost=" + lastReceiptCost +
                ", paymentDeadLine=" + paymentDeadLine +
                ", inv_reference='" + inv_reference + '\'' +
                ", registeredDate=" + registeredDate +
                ", remaining_amount=" + remaining_amount +
//                ", supplierRef='" + supplierRef + '\'' +
                ", total_amount=" + total_amount +
                ", total_amount_letter='" + total_amount_letter + '\'' +
                ", typeOrder=" + typeOrder +
                ", validation_Date=" + validation_Date +
//                ", valueAddedTax=" + valueAddedTax +
                '}';
    }

    public void setRemaining_amount_letter(double discount_amount, double pay_amount) {

    }
}
