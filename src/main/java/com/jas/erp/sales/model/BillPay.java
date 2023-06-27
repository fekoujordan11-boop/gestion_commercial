package com.jas.erp.sales.model;

import com.jas.erp.sales.Enums.PaymentMode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillPay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private PaymentMode modePayment;
    private double invoiceAmount;
    private double receiveAmount;
    private double returnAmount;
    private double sold;
}
