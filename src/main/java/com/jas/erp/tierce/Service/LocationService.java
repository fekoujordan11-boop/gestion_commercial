package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.model.Location;

public interface LocationService {

    Location create(LocationDTO locationDTO, long piers_id);
      Location update(LocationDTO locationDTO, long id,long piers_id);

}
