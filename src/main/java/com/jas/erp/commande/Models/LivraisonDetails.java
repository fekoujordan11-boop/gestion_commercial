package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import javax.persistence.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class LivraisonDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int dld_id;
    private String dld_productdesignation;
    private double dld_quantityorder;
    private int dld_productreference;
    private double dld_quantitysupply;
    private String dld_unitorder;
    private String dld_unitsupply;
    private Double dld_quantityremain;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liv_id", referencedColumnName = "del_id")
    @JsonBackReference
    private Livraison livraison;


}
