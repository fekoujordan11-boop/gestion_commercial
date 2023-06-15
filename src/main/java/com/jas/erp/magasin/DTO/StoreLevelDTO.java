package com.jas.erp.magasin.DTO;

import lombok.Data;

@Data
public class StoreLevelDTO {

    private int id;
    private int codeL;
    private int number;
    private String description;

    private int storeColumn;
}
