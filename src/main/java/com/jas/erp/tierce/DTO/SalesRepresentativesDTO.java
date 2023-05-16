package com.jas.erp.tierce.DTO;

import lombok.Data;

@Data
public class SalesRepresentativesDTO {

    private long id;
    private float commissionRate;
    private String description;
    private String idcard_file;
    private int reference;
}
