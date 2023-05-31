package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class CommandeDTO {

    private int ord_id;
    private Date ord_CreateDate;
    private Date ord_UpdateDate;
    private String ord_object;
    private String ord_reference;
    private double ord_TotalTAxe;
    private double ord_TotalAddTAxe;
    private int ord_IdCustomer;
    private  double ord_PreTAxAmount;
    private double ord_TotalIncome;
    private String ord_TotalAmountLetter;
    private String ord_TypeOrder;
    private int ord_IdSupplier;
    private Date ord_DeliveryDateDesired;
    private String ord_OrderCategory;

    private List<CommandeDetailDTO> commandeDetails = new ArrayList<>();
}
