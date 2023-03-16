package com.gestion_commerciale.gestion_commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
    private int ood_incometaxe;
    private Float ood_quantity;
    private String ood_reference;
    private  Float ood_unitprice;
    private Float ood_totalprice;
    private int ood_productreference;
    private Float ood_pretaxtotal;
    private Float ood_discountrate;
    private String ood_productdesignation;
    private Float ood_valueaddtaxe;
    private Float ood_discountamount;

    @OneToMany(mappedBy = "commandeDetails")
    @JsonBackReference
    private List<Commande> commande;


}
