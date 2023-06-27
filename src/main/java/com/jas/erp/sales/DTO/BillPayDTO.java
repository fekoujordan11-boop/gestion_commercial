package com.jas.erp.sales.DTO;

import lombok.Data;

@Data
public class BillPayDTO {

    private String modePayment;
    private double invoiceAmount;
    private double receiveAmount;
    private double returnAmount;
}
