package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.tierce.Enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RolePerson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    @Enumerated(EnumType.STRING)
    private Roles role;
    @OneToOne
    @JoinColumn( name="person_id" )
    @JsonManagedReference
    private Person  person;
     @OneToOne
     @JoinColumn( name="employe_id" )
     @JsonManagedReference
    private Employee job;
     @OneToOne
    @JoinColumn( name="sales_id" )
     @JsonManagedReference
    private SalesRepresentatives  sales;
    @OneToOne
    @JoinColumn( name="customer_id" )
    @JsonManagedReference
    private Customer customer;
    @OneToOne
    @JoinColumn( name="supplier_id" )
    @JsonManagedReference
    private Supplier supplier;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn( name="persAcc_id")
    @JsonManagedReference
    private PersonalAccount personalAccount;

}
