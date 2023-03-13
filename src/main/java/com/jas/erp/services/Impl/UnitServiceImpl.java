package com.jas.erp.services.Impl;

import com.jas.erp.dto.UnitDTO;
import com.jas.erp.models.Unit;
import com.jas.erp.repositories.UnitRepo;
import com.jas.erp.services.UnitService;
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
