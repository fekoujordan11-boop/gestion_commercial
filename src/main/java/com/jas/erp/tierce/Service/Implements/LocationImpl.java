package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.Mappers.LocationMappers;
import com.jas.erp.tierce.Repository.LocationRepo;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Service.LocationService;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.Statuts.ACTIVE;


@Service
@AllArgsConstructor
public class LocationImpl implements LocationService {

    private final LocationRepo locationRepo;
    private final PersonRepo personRepo;
    private final LocationMappers locationMappers;

    @Override
    public Location create(LocationDTO locationDTO, long personId) {
        Person person = findByPerson(personId);
        Location location = locationMappers.mapToDto(locationDTO,person);
        location.setStatuts(ACTIVE);
        return locationRepo.save(location);
    }

    @Override
    public Location update(LocationDTO locationDTO, long id, long personId) {
        Person person = findByPerson(personId);
        Location location = findLocationById(id);
        locationMappers.mapToUpdate(locationDTO,location,person);
        return locationRepo.save(location);
    }

    @Override
    public void delete(long id) {locationRepo.deleteById(id);}

    @Override
    public Optional<Location> locationById(long id) {return locationRepo.findById(id);}

    @Override
    public List<Location> list() {return locationRepo.findAll();}

    @Override
    public Location updateStatus(LocationDTO locationDTO, long id) {
        Location loc = findLocationById(id);
        loc.setStatuts(locationDTO.getStatuts());
        return locationRepo.save(loc);
    }

    private Person findByPerson(long id){return personRepo.findById(id).orElseThrow(()-> new ApiRequestException("person not found"));}
    private Location findLocationById(long id){return locationRepo.findById(id).orElseThrow(()-> new ApiRequestException("location not found"));}

}
