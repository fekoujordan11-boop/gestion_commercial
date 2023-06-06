package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String  bankAccountNumber;
    private String bankName ;
    private String con_email;
    private Double con_fixedPhoneNumber;
    private Double con_mobilePhoneNumber;
    private Double con_mobilePhoneNumber2;
    private String professionnalEmail;
    private String description;
    private String gender;
    private Date id_CardDelivranceDate;
    private String idCardDumber;
    @CreationTimestamp
    @Column(updatable = false)
    private Date creation_date;
    @UpdateTimestamp
    private Date last_update;
    private String name;
    private String pseudo;
    private Statuts statuts;
    @OneToMany(mappedBy = "user_id", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Location> adres = new ArrayList<>();
    private Roles role;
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
