package com.jas.erp.sales.DTO;


import lombok.Data;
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
   // private String supplierRef;
    private double total_amount;
    private String total_amount_letter;
  //private TypeOrder typeOrder;
    private Date validation_Date;
    private double valueAddedTax;

    private List<PaymentDTO> paymentDTOList;

}
