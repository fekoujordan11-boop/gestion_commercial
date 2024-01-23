package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.*;
import javax.validation.constraints.NotNull;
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
    @Column(nullable = false)
    private Date id_CardDelivranceDate;
    @Column(nullable = false)
    private String idCardDumber;
    @CreationTimestamp
    @Column(updatable = false)
    private Date creation_date;
    @UpdateTimestamp
    private Date last_update;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String prenoms;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statuts status;
    @OneToOne
    private MoralPerson moralPerson;
    private Boolean isSupplier;
    private Boolean isCustomer;
    @Enumerated(EnumType.STRING)
    private DefaultPerson defaultPerson;
    @ManyToOne
    @JoinColumn(name = "parent_company_id")
    @NotNull(message = "parent company can't be null")
    private BaseCompany baseCompany;
    @OneToMany(mappedBy = "userId", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Location> address = new ArrayList<>();
    @OneToMany(mappedBy = "userId", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Contact> contacts = new ArrayList<>();
    @OneToOne(mappedBy = "person")
    @JsonBackReference
    private RolePerson rolePerson;

}
