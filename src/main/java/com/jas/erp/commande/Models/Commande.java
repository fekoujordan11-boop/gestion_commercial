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
    @Column(updatable = false)
    private String ord_reference;
    private double ord_totaltaxe;
    private double ord_totaladdtaxe;
    private int ord_idcustomer;
    private  double ord_pretaxamount;
    private double ord_totalincome;
    private String ord_totalamountletter;
    private String ord_typeorder;
    private int ord_idsupplier;
    private Date ord_deliverydatedesired;
    private String ord_ordercategory;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL,fetch=FetchType.EAGER)
    @JsonManagedReference
    private List<CommandeDetails> commandedetails = new ArrayList<>();




}
