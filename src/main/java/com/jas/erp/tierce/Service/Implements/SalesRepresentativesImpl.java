package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Repository.SalesreprentativesRepo;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class SalesRepresentativesImpl implements SalesRepresentativesService {

   private final SalesreprentativesRepo salesreprentativesRepo;

    @Override
    public SalesRepresentatives create(SalesRepresentativesDTO salesRepresentativesDTO) {
        return null;
    }

    @Override
    public SalesRepresentatives update(SalesRepresentativesDTO salesRepresentativesDTO) {
        return null;
    }

    @Override
    public void delete(long id) {salesreprentativesRepo.deleteById(id);}

    @Override
    public List<SalesRepresentatives> liste() {return salesreprentativesRepo.findAll();}
}
