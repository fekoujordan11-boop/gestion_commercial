package com.gestion_commerciale.gestion_commande.Models;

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
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int inv_id;
    private Float inv_incometaxe;
    private Float inv_totalamount;
    private String inv_typeinvoice;
    private Float inv_advanceamount;
    private String inv_customerref;
    private Float inv_discountamount;
    private Float inv_discountrate;
    private Float inv_lastreceiptcost;
    private Date inv_paymentdeadline;
    private Float inv_pretaxttotal;
    private String inv_reference;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date inv_registereddate;
    private Float inv_remainingamount;
    private String inv_supplierref;
    private String inv_totalamountletter;
    private String inv_typeorder;
    private Date inv_validationdate;
    private Float inv_valueaddedtax;

    @OneToOne
    @JoinColumn(name = "reglement", referencedColumnName = "pay_id")
    private Reglement reglement;



}
