package com.gestion_commerciale.gestion_magasin.DTO;

import lombok.Data;

@Data
public class SectionDTO {

    private int sec_id;
    private String sec_code;
    private String sec_manager;
    private String sec_description;

    private int magasin;
}
