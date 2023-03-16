package com.gestion_commerciale.gestion_commande.Models;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Livraison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int del_id;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date del_deliverydate;
    private String del_order;
    private String del_refrence;
    private String del_supplier;

    @ManyToOne
    @JoinColumn(name = "livraisonD", referencedColumnName = "dld_id")
    @JsonManagedReference
    private LivraisonDetails livraisonDetails;

    @OneToOne
    @JoinColumn(name = "commande", referencedColumnName = "ord_id")
    private Commande commande;

}
