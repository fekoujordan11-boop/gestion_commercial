package gestion_produit.Services.Impl;

import gestion_produit.DTOS.UnitDTO;
import gestion_produit.Models.Unit;
import gestion_produit.Repositories.UnitRepo;
import gestion_produit.Services.UnitService;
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
