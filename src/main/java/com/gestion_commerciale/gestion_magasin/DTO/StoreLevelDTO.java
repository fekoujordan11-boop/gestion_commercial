package com.gestion_commerciale.gestion_magasin.DTO;

import lombok.Data;

@Data
public class StoreLevelDTO {

    private int stl_id;
    private int stl_code;
    private int stl_nombre;
    private String stl_description;

    private int storeColumn;
}
