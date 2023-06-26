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
    private int id;
    private double incomeTAxe;
    private double quantity;
    @Column(updatable = false)
    private String reference;
    private  double unitPrice;
    private double totalPrice;
    private String productReference;
    private double pretaxTotal;
    private String productDesignation;
    private double valueAddTAxe;
    private double amountAddTAxe;
    private double incomeAmount;
    private double discountRates;
    private double discountAmount;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "commande_id", referencedColumnName = "id")
    @JsonBackReference
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
