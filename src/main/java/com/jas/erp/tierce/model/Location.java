package com.jas.erp.tierce.model;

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
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;
    private String adress;
    private String city;
    private String country;
    private int phoneindicator;
    private String postalcode;
    private GeographicalArea geographicalArea;
    private Statuts statuts;
    @ManyToOne @JoinColumn(name="id", nullable=false)
    private Person user_id;
}
