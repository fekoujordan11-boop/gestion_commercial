package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int inv_id;
    private double inv_TotalAmount;
    private String inv_TypeInvoice;
    private double inv_AdvanceAmount;
    private String inv_CustomerRef;
    private double inv_LastReceiptCost;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate inv_PaymentDeadline;
    private double inv_PreTAxtTotal;
    private String inv_reference;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date inv_RegisteredDate;
    private double inv_RemainingAmount;
    private String inv_SupplierRef;
    private String inv_TotalAmountLetter;
    private String inv_TypeOrder;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate inv_ValidationDate;
    @Enumerated(EnumType.STRING)
    private Statut statut;

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Reglement> reglement = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "commande_id", referencedColumnName = "ord_id")
    private Commande commande;


}
