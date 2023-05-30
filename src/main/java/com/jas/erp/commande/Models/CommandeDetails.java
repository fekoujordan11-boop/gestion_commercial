package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class CommandeDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ood_id;
    private double ood_incomeTAxe;
    private double ood_quantity;
    @Column(updatable = false)
    private String ood_reference;
    private  double ood_unitPrice;
    private double ood_TotalPrice;
    private String ood_productReference;
    private double ood_pretaxTotal;
    private String ood_productDesignation;
    private double ood_valueAddTAxe;
    private double ood_amountAddTAxe;
    private double ood_incomeAmount;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "commande_id", referencedColumnName = "ord_id")
    @JsonBackReference
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
