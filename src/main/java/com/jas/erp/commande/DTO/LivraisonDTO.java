package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class LivraisonDTO {

    private int del_id;
    private Date del_delivery;
    private String del_order;
    private String del_reference;
    private String del_supplier;

    private int order;
    private List<LivraisonDetailsDTO> livraisonDetails = new ArrayList<>();
}
