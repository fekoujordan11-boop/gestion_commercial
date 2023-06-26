package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.commande.Enums.Statut;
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
    private int id;
    private double totalAmount;
    private String typeInvoice;
    private double advanceAmount;
    private String customerRef;
    private double lastReceiptCost;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate paymentDeadline;
    private double preTAxtTotal;
    private String reference;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date registeredDate;
    private double remainingAmount;
    private String supplierRef;
    private String totalAmountLetter;
    private String typeOrder;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate validationDate;
    @Enumerated(EnumType.STRING)
    private Statut statut;

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Reglement> reglement = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "commande_id", referencedColumnName = "ord_id")
    private Commande commande;


}
