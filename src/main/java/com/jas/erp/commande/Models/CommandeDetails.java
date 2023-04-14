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
    private Double ood_incometaxe;
    private Double ood_quantity;
    private String ood_reference;
    private  Double ood_unitprice;
    private String ood_productreference;
    private Double ood_pretaxtotal;
    private String ood_productdesignation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commande_id", referencedColumnName = "ord_id")
    @JsonBackReference
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "pro_id")
    @JsonIgnore
    private Product product;

}
