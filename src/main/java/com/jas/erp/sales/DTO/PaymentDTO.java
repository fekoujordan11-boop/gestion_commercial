package com.jas.erp.sales.DTO;

import com.jas.erp.sales.Enums.PaymentMode;
import com.jas.erp.sales.Enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDTO {

    private long pay_id;
    private double pay_amount;
    private String pay_amount_letter;
    private PaymentMode paymentMode;
    private Date payment_date;
    private String supplier_account_ref;
    private String pay_VISA;
    private Status status;
    private String payment_state;
}
