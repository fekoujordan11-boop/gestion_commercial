package com.jas.erp.produit.DTOS;

import lombok.Data;

import java.util.Date;

@Data
public class CategorieDTO {

    private Long cat_id;
    private String cid;
    private String key;
    private Date createDate;
    private Date lastUpdate;
    private String name;

}
