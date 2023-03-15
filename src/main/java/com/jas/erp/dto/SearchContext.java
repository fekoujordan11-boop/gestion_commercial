package com.jas.erp.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class SearchContext implements Serializable {

    private String key;
    private String mark;
    private String designation;
    private String reference;
    }
