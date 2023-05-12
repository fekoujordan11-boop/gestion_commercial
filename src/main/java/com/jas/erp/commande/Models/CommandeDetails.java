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
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class CommandeDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ood_id;
    private double ood_incometaxe;
    private double ood_quantity;
    @Column(updatable = false)
    private String ood_reference;
    private  double ood_unitprice;
    private double ood_totalprice;
    private String ood_productreference;
    private double ood_pretaxtotal;
    private String ood_productdesignation;
    private double ood_valueaddtaxe;
    private double ood_amountaddtaxe;
    private double ood_incomeamount;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "commande_id", referencedColumnName = "ord_id")
    @JsonBackReference
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
