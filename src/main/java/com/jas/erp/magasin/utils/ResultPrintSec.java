package com.jas.erp.magasin.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ResultPrintSec {

    private String codec;
    private String manager;
    private String nom;
    private String description;
    private Date creationDate;
    private Date lastUpdate;
}
