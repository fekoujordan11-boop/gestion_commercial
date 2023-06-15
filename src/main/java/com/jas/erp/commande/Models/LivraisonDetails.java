package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class LivraisonDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String productDesignation;
    private double quantityOrder;
    private String productReference;
    private double quantitySupply;
    private String unitOrder;
    private String unitSupply;
    private double quantityRemain;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livraison", referencedColumnName = "id")
    @JsonBackReference
    private Livraison livraison;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
