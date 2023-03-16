package com.gestion_commerciale.gestion_magasin.DTO;

import lombok.Data;

@Data
public class StoreColumnDTO {

    private int col_id;
    private int col_code;
    private String col_description;

    private int section;
}
