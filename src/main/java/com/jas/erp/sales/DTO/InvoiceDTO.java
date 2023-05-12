package com.jas.erp.sales.DTO;

import com.jas.erp.sales.Enums.TypeOrder;
import jdk.jfr.Percentage;
import lombok.Data;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;


@Data
public class InvoiceDTO {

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

}
