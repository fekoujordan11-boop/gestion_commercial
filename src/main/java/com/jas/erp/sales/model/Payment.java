package com.jas.erp.sales.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.sales.Enums.PaymentMode;
import com.jas.erp.sales.Enums.Status;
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

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long pay_id;
    private double pay_amount;
    private String pay_amount_letter;
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;
    @CreationTimestamp
    private Date payment_date;
    private String supplier_account_ref;
    private String Pay_VISA;
    private String payment_state;
    @Enumerated(value = EnumType.STRING)
    private Status status;
    @ManyToOne
    @JsonBackReference
    private Invoice invoice;

    @ManyToOne
    @JsonBackReference
    private Cash cash;

    @Override
    public String toString() {
        return "Payment{" +
                "pay_id=" + pay_id +
                ", pay_amount=" + pay_amount +
                ", paymentMode=" + paymentMode +
                ", payment_date=" + payment_date +
                ", supplier_account_ref='" + supplier_account_ref + '\'' +
                ", Pay_VISA='" + Pay_VISA + '\'' +
                ", payment_state='" + payment_state + '\'' +
                '}';
    }

// getTime method
    public Date getTimestamp() {
        Date currentDate = new Date();
        currentDate.getTime();
        return currentDate;
    }
}
