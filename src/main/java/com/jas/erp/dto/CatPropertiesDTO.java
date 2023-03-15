package com.jas.erp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jas.erp.models.Category;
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
