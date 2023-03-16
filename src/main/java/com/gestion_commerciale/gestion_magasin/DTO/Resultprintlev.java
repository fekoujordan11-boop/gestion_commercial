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
public class Resultprintlev {

    private int stl_code;
    private Date stl_datecreation;
    private String stl_description;
    private Date stl_lastupdate;
    private int stl_nombre;
    private int col_code;
}
