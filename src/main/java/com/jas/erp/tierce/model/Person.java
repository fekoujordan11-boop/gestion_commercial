package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.tierce.Enums.TypePerson;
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
    @Column(nullable = false)
    private String  bankAccountNumber;
    @Column(nullable = false)
    private String bankName ;
    private String description;
    @Column(nullable = false)
    private String gender;
    private Date idCardDelivranceDate;
    @Column(nullable = false)
    private String idCardDumber;
    @CreationTimestamp
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    private Date lastUpdate;
    @Column(nullable = false)
    private String lastName;
    @Column(nullable = false)
    private String firstName;
    @Enumerated(EnumType.STRING)
    private Statuts status;
    @Enumerated(EnumType.STRING)
    private TypePerson typePerson;

    @OneToOne(cascade=CascadeType.ALL)
    private Customer customer;
    @OneToOne(cascade=CascadeType.ALL)
    private SalesRepresentatives sales;
    @OneToOne(cascade=CascadeType.ALL)
    private Employee employee;
    @OneToOne(cascade=CascadeType.ALL)
    private Supplier supplier;


    @ManyToOne
    @JoinColumn(name = "parent_company_id")
//    @NotNull(message = "parent company can't be null")
    private BaseCompany baseCompany;
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Location> address = new ArrayList<>();
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Contact> contacts = new ArrayList<>();



}
