package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.UnitDTO;
import com.jas.erp.produit.Models.Unit;
public interface UnitService {

    Unit createUnit(UnitDTO unitDTO);
}
