package com.jas.erp.produit.DTOS;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.sql.Date;

@Data
public class CategorieDTO {

    private Long cat_id;
    private String cid;
    private String key;
    private String description;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date createDate;
    private Date lastUpdate;
    private String name;

}
