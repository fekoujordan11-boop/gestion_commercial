package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ord_id;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date ord_createdate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date ord_updatedate;
    private String ord_object;
    private String ord_reference;
    private Double ord_totaltaxe;
    private int ord_idcustomer;
    private  Double ord_pretaxamount;
    private String ord_totalamountletter;
    private Double ord_totaldiscount;
    private String ord_typeorder;
    private Double ord_discountrates;
    private int ord_idsupplier;
    private Date ord_deliverydatedesired;
    private String ord_ordercategory;
    private Double ord_valueaddtaxe;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<CommandeDetails> commandedetails = new ArrayList<>();




}
