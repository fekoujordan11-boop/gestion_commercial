package com.gestion_commerciale.gestion_commande.Models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ord_id;
    private int ord_amount;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date ord_createdate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date ord_updatedate;
    private String ord_object;
    private String ord_reference;
    private int ord_totaltaxe;
    private int ord_idcustomer;
    private  int ord_pretaxamount;
    private String ord_totalamountletter;
    private Float ord_totaldiscount;
    private String ord_typeorder;
    private Float ord_discountrates;
    private int ord_idsupplier;
    private Date ord_deliverydatedesired;
    private String ord_ordercategory;


    @ManyToOne
    @JoinColumn(name = "commandeD", referencedColumnName = "ood_id")
    @JsonManagedReference
    private CommandeDetails commandeDetails;

//    @OneToOne(mappedBy = "commande")
//    private Delivery delivery;




}
