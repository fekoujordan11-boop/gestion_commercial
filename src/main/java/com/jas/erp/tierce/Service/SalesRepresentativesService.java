package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.SalesRepresentatives;

import java.util.List;

public interface SalesRepresentativesService {

    SalesRepresentatives create(SalesRepresentativesDTO salesRepresentativesDTO);
    SalesRepresentatives update(SalesRepresentativesDTO salesRepresentativesDTO);
    void delete(long id);
    List<SalesRepresentatives> liste();
    SalesRepresentatives updateStatus(SalesRepresentativesDTO salesRepresentativesDTO, long id);

}
