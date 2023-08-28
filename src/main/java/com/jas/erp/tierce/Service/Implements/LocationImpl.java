package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.LocationRepo;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Service.LocationService;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.Statuts.DISABLED;

@Service
@AllArgsConstructor
public class LocationImpl implements LocationService {

    private final LocationRepo locationRepo;
    private final PersonRepo personrepo;
    @Override
    public Location create(LocationDTO locationDTO, long piers_id) {
        Location lo = new Location();
        lo.setStatuts(DISABLED);
        return getLocation(locationDTO, piers_id, lo);
    }

    private Location getLocation(LocationDTO locationDTO, long piers_id, Location lo) {
        Person per = personrepo.findById(piers_id).orElseThrow(EntityNotFoundException::new);
        lo.setUserId(per);
        lo.setAddress(locationDTO.getAddress());
        lo.setCity(locationDTO.getCity());
        lo.setCountry(locationDTO.getCountry());
        lo.setPhoneIndicator(locationDTO.getPhoneIndicator());
        lo.setPostalCode(locationDTO.getPostcode());
        lo.setGeographicalArea(locationDTO.getGeographicalArea());
        return locationRepo.save(lo);
    }

    @Override
    public Location update(LocationDTO locationDTO, long id, long piers_id) {
        Location lo = locationRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        return getLocation(locationDTO, piers_id, lo);
    }

    @Override
    public void delete(long id) {locationRepo.deleteById(id);}

    @Override
    public Optional<Location> locationById(long id) {return locationRepo.findById(id);}

    @Override
    public List<Location> list() {return locationRepo.findAll();}

    @Override
    public Location updateStatus(LocationDTO locationDTO, long id) {
        Location loc = locationRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        loc.setStatuts(locationDTO.getStatuts());
        return locationRepo.save(loc);
    }
}
