package com.jas.erp.commande.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.commande.Enums.TypeOrder;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.RolePerson;
import com.jas.erp.tierce.model.Supplier;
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
    private int id;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date createDate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date updateDate;
    private String object;
    @Column(updatable = false)
    private String reference;
    private double totalTAxe;
    private double totalAddTAxe;
    private  double preTAxAmount;
    private double totalIncome;
    private String totalAmountLetter;
    @Enumerated(EnumType.STRING)
    private TypeOrder typeOrder;
    private Date deliveryDateDesired;
    private String orderCategory;

    @OneToOne(mappedBy = "command")
    @JsonBackReference
    @JoinColumn(name = "inv_command")
    private Invoice invoice;

//    @ManyToOne
//    @JoinColumn(name = "customer", referencedColumnName = "id")
//    @JsonBackReference
//    private Customer customer;
//    @ManyToOne
//    @JoinColumn(name = "supplier", referencedColumnName = "id")
//    @JsonBackReference
//    private Supplier supplier;

    @ManyToOne
    @JoinColumn(name = "role", referencedColumnName = "id")
    @JsonBackReference
    private RolePerson rolePerson;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL,fetch=FetchType.EAGER)
    @JsonManagedReference
    private List<CommandeDetails> commandeDetails = new ArrayList<>();




}
