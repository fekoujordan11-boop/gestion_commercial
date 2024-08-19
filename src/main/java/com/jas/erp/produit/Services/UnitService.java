package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.UnitDTO;
import com.jas.erp.produit.Models.Unit;

import java.util.List;

public interface UnitService {

    Unit createUnit(UnitDTO unitDTO);
    Unit updateUnit(UnitDTO unitDTO,Long id);
    List<Unit> getAllUnit();
    Unit getById(Long id);
    void deleteUnit(Long id);
}
