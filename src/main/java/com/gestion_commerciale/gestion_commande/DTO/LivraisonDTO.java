package com.gestion_commerciale.gestion_commande.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class LivraisonDTO {

    private int del_id;
    private Date del_deliverydate;
    private String del_order;
    private String del_refrence;
    private String del_supplier;

    private int order;
    private int deliveryDetails;
}
