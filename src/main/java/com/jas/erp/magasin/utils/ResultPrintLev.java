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
public class ResultPrintLev {

    private String code;
    private Date dateCreation;
    private String description;
    private Date lastUpdate;
    private int number;
    private String codes;
}
