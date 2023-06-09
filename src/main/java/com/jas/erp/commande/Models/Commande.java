package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.sales.model.Invoice;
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
    private Date ord_CreateDate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date ord_UpdateDate;
    private String ord_object;
    @Column(updatable = false)
    private String ord_reference;
    private double ord_TotalTAxe;
    private double ord_TotalAddTAxe;
    private int ord_IdCustomer;
    private  double ord_PreTAxAmount;
    private double ord_TotalIncome;
    private String ord_TotalAmountLetter;
    private String ord_TypeOrder;
    private int ord_IdSupplier;
    private Date ord_DeliveryDateDesired;
    private String ord_OrderCategory;
    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "inv_command")
    private Invoice invoice;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL,fetch=FetchType.EAGER)
    @JsonManagedReference
    private List<CommandeDetails> commandeDetails = new ArrayList<>();




}
