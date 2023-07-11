package com.jas.erp.tierce.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesRepresentatives {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private float commissionRate;
    private String description;
    private String idCard_file;
    private String reference;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;
    @OneToOne(mappedBy = "person")
    @JsonBackReference
    private RolePerson rolePerson;
}
