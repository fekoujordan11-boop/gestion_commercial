package com.jas.erp.tierce.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    @Enumerated(EnumType.STRING)
    private DefaultPerson isDefault;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn( name="moralperson_id")
    private MoralPerson moral_person;
    @OneToOne(mappedBy = "person")
    @JsonBackReference
    private RolePerson rolePerson;


}
