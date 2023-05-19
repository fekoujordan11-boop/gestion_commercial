package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.model.Person;
import lombok.Data;

@Data
public class LocationDTO {

    private  long id;
    private String adress;
    private String city;
    private int phoneindicator;
    private String postalcode;
    private long user_id;

}
