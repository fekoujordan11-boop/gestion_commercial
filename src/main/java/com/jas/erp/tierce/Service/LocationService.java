package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.model.Location;

import java.util.List;
import java.util.Optional;

public interface LocationService {

    Location create(LocationDTO locationDTO, long personId);
    Location update(LocationDTO locationDTO, long id,long personId);
    void delete(long id);
    Optional<Location> locationById(long id);
    List<Location> list();
    Location updateStatus(LocationDTO locationDTO, long id);

}
