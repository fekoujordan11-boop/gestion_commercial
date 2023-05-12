package com.jas.erp.sales.DTO;

import com.jas.erp.sales.Enums.PaymentMode;
import lombok.Data;
import java.util.Date;

@Data
public class PaymentDTO {
    private long pay_id;
    private float pay_amount;
    private PaymentMode paymentMode;
    private Date payment_date;
    private String supplier_account_ref;
    private String Pay_VISA;
    private String payment_state;
}
