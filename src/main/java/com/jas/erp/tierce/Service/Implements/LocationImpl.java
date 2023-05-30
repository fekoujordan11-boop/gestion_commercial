package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.Repository.LocationRepo;
import com.jas.erp.tierce.Repository.Personrepo;
import com.jas.erp.tierce.Service.LocationService;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;

@Service
@AllArgsConstructor
public class LocationImpl implements LocationService {

    private final LocationRepo locationRepo;
    private final Personrepo personrepo;
    @Override
    public Location create(LocationDTO locationDTO) {
        Location lo = new Location();
        lo.setAdress(locationDTO.getAdress());
        lo.setCity(locationDTO.getCity());
        lo.setPhoneindicator(locationDTO.getPhoneindicator());
        lo.setPostalcode(locationDTO.getPostalcode());
        lo.setGeographicalArea(locationDTO.getGeographicalArea());
        lo.setStatuts(locationDTO.getStatuts());
//        Person per = personrepo.findById(locationDTO.getUser_id()).orElseThrow(EntityNotFoundException::new);
//        lo.setUser_id(per);
        return locationRepo.save(lo);
    }
}
