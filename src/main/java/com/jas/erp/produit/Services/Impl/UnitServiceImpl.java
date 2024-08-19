package com.jas.erp.produit.Services.Impl;

import com.jas.erp.produit.DTOS.UnitDTO;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Repositories.UnitRepo;
import com.jas.erp.produit.Services.UnitService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
@AllArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final UnitRepo unitRepo;

    @Override
    public Unit createUnit(UnitDTO unitDTO) {
        Unit un = new Unit();
        un.setName(unitDTO.getName());
        un.setSymbol(unitDTO.getSymbol());
        return unitRepo.save(un);
    }

    @Override
    public Unit updateUnit(UnitDTO unitDTO,Long id) {
        unitRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("this unit don't exist"));
        Unit un = new Unit();
        un.setName(unitDTO.getName());
        un.setSymbol(unitDTO.getSymbol());
        return unitRepo.save(un);
    }

    @Override
    public List<Unit> getAllUnit() {
        return unitRepo.findAll();
    }

    @Override
    public Unit getById(Long id) {
        return unitRepo.getById(id);
    }

    @Override
    public void deleteUnit(Long id) {
        unitRepo.deleteById(id);
    }


}
