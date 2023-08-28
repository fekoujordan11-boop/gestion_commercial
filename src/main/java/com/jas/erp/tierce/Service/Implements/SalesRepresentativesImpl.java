package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.SalesreprentativesRepo;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

import static com.jas.erp.tierce.Enums.Statuts.DISABLED;

@Service
@AllArgsConstructor
public class SalesRepresentativesImpl implements SalesRepresentativesService {

   private final SalesreprentativesRepo salesreprentativesRepo;

    @Override
    public SalesRepresentatives create(SalesRepresentativesDTO salesRepresentativesDTO) {
        SalesRepresentatives sp = new SalesRepresentatives();
        sp.setCommissionRate(salesRepresentativesDTO.getCommissionRate());
        sp.setDescription(salesRepresentativesDTO.getDescription());
        sp.setIdCard_file(salesRepresentativesDTO.getSdcard_file());
        sp.setReference(generateRef());
        sp.setStatuts(DISABLED);
        return salesreprentativesRepo.save(sp);
    }

    @Override
    public SalesRepresentatives update(SalesRepresentativesDTO salesRepresentativesDTO) {
        SalesRepresentatives sp = new SalesRepresentatives();
        sp.setId(salesRepresentativesDTO.getId());
        sp.setCommissionRate(salesRepresentativesDTO.getCommissionRate());
        sp.setDescription(salesRepresentativesDTO.getDescription());
        sp.setIdCard_file(salesRepresentativesDTO.getSdcard_file());
        sp.setReference(generateRef());
        return salesreprentativesRepo.save(sp);
    }

    @Override
    public void delete(long id) {salesreprentativesRepo.deleteById(id);}

    @Override
    public List<SalesRepresentatives> liste() {return salesreprentativesRepo.findAll();}

    @Override
    public SalesRepresentatives updateStatus(SalesRepresentativesDTO salesRepresentativesDTO, long id) {
        SalesRepresentatives sp = salesreprentativesRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        sp.setStatuts(salesRepresentativesDTO.getStatuts());
        return salesreprentativesRepo.save(sp);
    }

    public String generateRef(){
        long lastId;
        if (salesreprentativesRepo.lastId() == null) {
            lastId = 1;
        } else {
            lastId = salesreprentativesRepo.lastId() +1;
        }
        String reference = String.format("%05d", lastId);
        return reference;
    }
}
