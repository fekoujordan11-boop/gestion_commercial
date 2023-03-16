package com.gestion_commerciale.gestion_magasin.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ResultPrintsec {

    private String sec_code;
    private String sec_manager;
    private String str_nom;
    private String sec_description;
    private Date sec_creationdate;
    private Date sec_lastupdate;
}
