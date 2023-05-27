package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.Employee;
import com.jas.erp.tierce.model.MoralPerson;

import java.util.List;

public interface MoralPersonService {

    MoralPerson create(MoralPersonDTO moralPersonDTO);
    MoralPerson update(MoralPersonDTO moralPersonDTO);
    void delete(long id);
    List<MoralPerson> liste();

}
