package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.CatPropertiesDTO;
import com.jas.erp.produit.Models.Cat_properties;


import java.util.List;

public interface Cat_properties_Service {

    Cat_properties createProp(CatPropertiesDTO catPropertiesDTO);
    List<CatPropertiesDTO> findAllPropertiesByCatId (String catKey);
}
