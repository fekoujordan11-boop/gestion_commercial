package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.commande.Enums.Statut;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Reglement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private double amount;
    @CreationTimestamp
    private Date PaymentDate;
    private int supplierAccountRef;
    private String visa;
    private String object;
    @Enumerated(EnumType.STRING)
    private Statut statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "facture_id", referencedColumnName = "inv_id")
    @JsonBackReference
    private Facture facture;


}
