package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface LocationMappers {

    Location mapToDto(LocationDTO locationDTO, Person person);
    @Mapping(target = "locationId", ignore = true)
    @Mapping(target = "statuts", ignore = true)
    Location mapToUpdate(LocationDTO locationDTO, @MappingTarget Location location, Person person);
}
