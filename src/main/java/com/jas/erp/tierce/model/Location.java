package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.tierce.Enums.GeographicalArea;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long locationId;
    private String addresse;
    private String city;
    private String country;
    private int phoneIndicator;
    private String postalCode;
    @Enumerated(EnumType.STRING)
    private GeographicalArea geographicalArea;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id",referencedColumnName = "id")
    @JsonBackReference
    private Person person;
}
