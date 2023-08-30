package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.model.Location;



public interface LocationMapper {
    Location mapToLocationDTO(LocationDTO locationDTO);
    LocationDTO mapToLocation(Location location);
}
