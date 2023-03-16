package com.gestion_commerciale.gestion_produit.Services;

import com.gestion_commerciale.gestion_produit.DTOS.ProductLineDTO;
import com.gestion_commerciale.gestion_produit.Models.Productline;


import java.util.List;
import java.util.Optional;

public interface ProductUnitService {

    Productline addLine(ProductLineDTO productLineDTO);
    Productline Update(ProductLineDTO productLineDTO);
    List<Productline> AllLine();
    Optional<Productline>getLine(Long line_id);
    void delete (Long line_id);

}
