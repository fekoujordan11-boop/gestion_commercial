package com.jas.erp.commande.DTO;

import com.jas.erp.commande.Enums.TypeOrder;
import com.jas.erp.tierce.model.Person;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class CommandeDTO {

    private int id;
    private Date createDate;
    private Date updateDate;
    private String object;
    private String reference;
    private double totalTAxe;
    private double totalAddTAxe;
    private int idCustomer;
    private  double preTAxAmount;
    private double totalIncome;
    private String totalAmountLetter;
    private TypeOrder typeOrder;
    private int idSupplier;
    private Date deliveryDateDesired;
    private String orderedCategory;
    private Person person;
    private List<CommandeDetailDTO> commandeDetails = new ArrayList<>();
}
