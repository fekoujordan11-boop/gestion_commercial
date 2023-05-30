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
    private int dld_id;
    private String dld_productDesignation;
    private double dld_quantityOrder;
    private String dld_productReference;
    private double dld_quantitySupply;
    private String dld_unitOrder;
    private String dld_unitSupply;
    private double dld_quantityRemain;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liv_id", referencedColumnName = "del_id")
    @JsonBackReference
    private Livraison livraison;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
