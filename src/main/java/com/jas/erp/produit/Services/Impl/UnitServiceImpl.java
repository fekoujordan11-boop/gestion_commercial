package com.jas.erp.produit.Services.Impl;

import com.jas.erp.produit.DTOS.UnitDTO;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Repositories.UnitRepo;
import com.jas.erp.produit.Services.UnitService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final UnitRepo unitRepo;

    @Override
    public Unit createunit(UnitDTO unitDTO) {
        Unit un = new Unit();
        un.setName(unitDTO.getName());
        un.setSymbol(unitDTO.getSymbol());
        return unitRepo.save(un);
    }
}
