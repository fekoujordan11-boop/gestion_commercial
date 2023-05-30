package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.GeographicalArea;
import com.jas.erp.tierce.Enums.Statuts;

import lombok.Data;

@Data
public class LocationDTO {

    private  long id;
    private String address;
    private String city;
    private String country;
    private int phoneIndicator;
    private String postcode;
    private long user_id;
    private GeographicalArea geographicalArea;
    private Statuts statuts;

}
