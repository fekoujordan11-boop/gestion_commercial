package com.jas.erp.services;

import com.jas.erp.dto.ProductLineDTO;
import com.jas.erp.models.Productline;


import java.util.List;
import java.util.Optional;

public interface ProductUnitService {

    Productline addLine(ProductLineDTO productLineDTO);
    Productline Update(ProductLineDTO productLineDTO);
    List<Productline> AllLine();
    Optional<Productline>getLine(Long line_id);
    void delete (Long line_id);

}
