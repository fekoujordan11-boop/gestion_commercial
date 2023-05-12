package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jas.erp.produit.Models.Product;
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
    private String dld_productreference;
    private double dld_quantitysupply;
    private String dld_unitorder;
    private String dld_unitsupply;
    private double dld_quantityremain;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liv_id", referencedColumnName = "del_id")
    @JsonBackReference
    private Livraison livraison;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
