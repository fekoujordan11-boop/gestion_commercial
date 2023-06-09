package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
    // @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    private Roles role;
    @OneToOne
    @JoinColumn( name="person_id" )
    private Person  person;
     @OneToOne
    @JoinColumn( name="employe_id" )
    private Employee job;
     @OneToOne
    @JoinColumn( name="sales_id" )
    private SalesRepresentatives  sales;
    @OneToOne
    @JoinColumn( name="customer_id" )
    private Customer customer;
    @OneToOne
    @JoinColumn( name="supplier_id" )
    private Supplier supplier;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn( name="persAcc_id")
    private PersonalAccount personalAccount;

}
