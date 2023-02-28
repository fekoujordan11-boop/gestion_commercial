package gestion_produit.Assembler;

import gestion_produit.DTOS.CatPropertiesDTO;
import gestion_produit.Models.Cat_properties;


public interface CategoryDtoAssembler {
    public CatPropertiesDTO buildPropertyDto(Cat_properties catproperties);
}
