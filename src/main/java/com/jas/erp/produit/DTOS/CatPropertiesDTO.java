package com.jas.erp.produit.DTOS;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jas.erp.produit.Models.Category;
import lombok.Data;

@Data
public class CatPropertiesDTO  {
    private String range;
    private String key;
    private String name;
    private String mark;
    private String color;
 @JsonProperty(required = true)
    public Category category;
}
