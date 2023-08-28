package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.MoralPerson;

import java.util.List;
import java.util.Optional;

public interface MoralPersonService {
    MoralPerson create(MoralPersonDTO moralPersonDTO);
    MoralPerson update(MoralPersonDTO moralPersonDTO);
    void delete(long id);
    List<MoralPerson> liste();
    MoralPerson updateStatus(MoralPersonDTO moralPersonDTO, long id);
}
