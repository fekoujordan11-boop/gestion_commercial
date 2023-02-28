package gestion_produit.DTOS;

import com.fasterxml.jackson.annotation.JsonProperty;
import gestion_produit.Models.Category;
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
