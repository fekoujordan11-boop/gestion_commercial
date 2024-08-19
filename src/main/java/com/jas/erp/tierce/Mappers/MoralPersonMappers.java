package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.MoralPersonResponse;
import com.jas.erp.tierce.Response.MoralPersonResponseUpdate;
import com.jas.erp.tierce.model.MoralPerson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface MoralPersonMappers {

    MoralPerson mapToDTO(MoralPersonDTO moralPersonDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    MoralPerson mapToUpdate(MoralPersonDTO moralPersonDTO, @MappingTarget MoralPerson moralPerson);

    MoralPersonResponse mapToEntity(MoralPerson moralPerson);
    MoralPersonResponseUpdate mapToUpdateResponse(MoralPerson moralPerson);

    MoralPerson mapToResponseUpdate(MoralPersonResponseUpdate moralPersonResponseUpdate);
    MoralPerson mapToResponse(MoralPersonResponse moralPersonResponse);


}
