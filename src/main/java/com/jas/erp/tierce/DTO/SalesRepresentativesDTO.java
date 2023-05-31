package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

@Data
public class SalesRepresentativesDTO {

    private long id;
    private float commissionRate;
    private String description;
    private String sdcard_file;
    private String reference;
    private Statuts statuts;
}
