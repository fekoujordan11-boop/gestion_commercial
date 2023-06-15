package com.jas.erp.commande.DTO;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class LivraisonDTO {

    private int id;
    private Date delivery;
    private String order;
    private String reference;
    private String supplier;

    private int commande;
    private List<LivraisonDetailsDTO> livraisonDetails = new ArrayList<>();
}
