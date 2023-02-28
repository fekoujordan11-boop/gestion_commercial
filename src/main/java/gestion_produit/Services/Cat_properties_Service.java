package gestion_produit.Services;

import gestion_produit.DTOS.CatPropertiesDTO;
import gestion_produit.Models.Cat_properties;


import java.util.List;

public interface Cat_properties_Service {

    Cat_properties createProp(CatPropertiesDTO catPropertiesDTO);
    List<CatPropertiesDTO> findAllPropertiesByCatId (String catKey);
}
