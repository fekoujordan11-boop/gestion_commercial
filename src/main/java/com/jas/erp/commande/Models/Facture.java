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
    private Double inv_totalamount;
    private String inv_typeinvoice;
    private Double inv_advanceamount;
    private Double inv_discountrates;
    private String inv_customerref;
    private Double inv_discountamount;
    private Double inv_lastreceiptcost;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate inv_paymentdeadline;
    private Double inv_pretaxttotal;
    private String inv_reference;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date inv_registereddate;
    private Double inv_remainingamount;
    private String inv_supplierref;
    private String inv_totalamountletter;
    private String inv_typeorder;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate inv_validationdate;
    @Enumerated(EnumType.STRING)
    private Statut statut;

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Reglement> reglement = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "commande_id", referencedColumnName = "ord_id")
    private Commande commande;


}
