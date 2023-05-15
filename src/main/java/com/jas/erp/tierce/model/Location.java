package com.jas.erp.tierce.model;

import com.jas.erp.tierce.Enums.GeographicalArea;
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
    private int phoneindicator;
    private String postalcode;
    private GeographicalArea geographicalArea;
}
