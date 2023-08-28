package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.MoralPerson;
import org.mapstruct.Mapper;

@Mapper
public interface MoralPersonMapper {
    MoralPerson mapToMoralPersonDTO(MoralPersonDTO moralPersonDTO);
    MoralPersonDTO mapToMoralPerson(MoralPerson moralPerson);
}
