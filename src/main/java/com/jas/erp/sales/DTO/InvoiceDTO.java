package com.jas.erp.sales.DTO;


import com.jas.erp.sales.model.Payment;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Data
public class InvoiceDTO {

    private float Advanced_amount;
    private float Discount_amount;
    private Date paymentDeadLine;
    private double preTaxTotal;
    private double discount_rate;
    private Date registeredDate;
    private float remaining_amount;
    private double total_amount;
    private String total_amount_letter;
    private Date validation_Date;
    private double valueAddedTax;

    private List<PaymentDTO> paymentDTOS ;

    public InvoiceDTO() {
        paymentDTOS = new ArrayList<>();
    }

    // Getter and setter methods for other properties

    public List<PaymentDTO> getPaymentDTOS() {
        return paymentDTOS;
    }

    public void setPaymentDTOS(List<PaymentDTO> paymentDTOS) {
        this.paymentDTOS = paymentDTOS;
    }
}
