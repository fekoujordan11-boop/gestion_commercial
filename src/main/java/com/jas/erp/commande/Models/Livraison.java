package com.jas.erp.commande.Models;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Livraison {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date deliveryDate;
    private String order;
    private String reference;
    private String supplier;

    @ManyToOne
    @JoinColumn(name = "commande", referencedColumnName = "ord_id")
    private Commande commande;

    @OneToMany(mappedBy = "livraison", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<LivraisonDetails> livraisonDetails = new ArrayList<>();
}
