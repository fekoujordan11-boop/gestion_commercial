package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Repository.Personrepo;
import com.jas.erp.tierce.Service.LocationService;
import com.jas.erp.tierce.Service.PersonService;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PersonImpl implements PersonService {

    private final Personrepo personrepo;
    private final LocationService locationService;

    @Override
    public Person create(PersonDTO personDTO) {
        Person pers = new Person();
        pers.setBankAccountNumber(personDTO.getBankAccountNumber());
        pers.setBankName(personDTO.getBankName());
        pers.setCon_email(personDTO.getCon_email());
        pers.setCon_fixedPhoneNumber(personDTO.getCon_fixedPhoneNumber());
        pers.setCon_mobilePhoneNumber(personDTO.getCon_mobilePhoneNumber());
        pers.setCon_mobilePhoneNumber2(personDTO.getCon_mobilePhoneNumber2());
        pers.setProfessionnalEmail(personDTO.getProfessionnalEmail());
        pers.setDescription(personDTO.getDescription());
        pers.setGender(personDTO.getGender());
        pers.setId_cardDelivranceDate(personDTO.getId_cardDelivranceDate());
        pers.setIdCardDumber(personDTO.getIdCardDumber());
        pers.setName(personDTO.getName());
        pers.setPseudo(personDTO.getPseudo());
        pers.setStatuts(personDTO.getStatuts());

        List<Location> adress = new ArrayList<>();
        for (LocationDTO loc : personDTO.getAdres()){
            Location lo = locationService.create(loc);
            lo.setUser_id(pers);
            adress.add(lo);
        }
        pers.setAdres(adress);
        return personrepo.save(pers);
    }

    @Override
    public Person update(PersonDTO personDTO) {
        Person pers = new Person();
        pers.setId(personDTO.getId());
        pers.setBankAccountNumber(personDTO.getBankAccountNumber());
        pers.setBankName(personDTO.getBankName());
        pers.setCon_email(personDTO.getCon_email());
        pers.setCon_fixedPhoneNumber(personDTO.getCon_fixedPhoneNumber());
        pers.setCon_mobilePhoneNumber(personDTO.getCon_mobilePhoneNumber());
        pers.setCon_mobilePhoneNumber2(personDTO.getCon_mobilePhoneNumber2());
        pers.setProfessionnalEmail(personDTO.getProfessionnalEmail());
        pers.setDescription(personDTO.getDescription());
        pers.setGender(personDTO.getGender());
        pers.setId_cardDelivranceDate(personDTO.getId_cardDelivranceDate());
        pers.setIdCardDumber(personDTO.getIdCardDumber());
        pers.setName(personDTO.getName());
        pers.setPseudo(personDTO.getPseudo());
        pers.setStatuts(personDTO.getStatuts());

        List<Location> adress = new ArrayList<>();
        for (LocationDTO loc : personDTO.getAdres()){
            Location lo = new Location();
            lo.setId(loc.getId());
            lo.setAdress(loc.getAdress());
            lo.setCity(loc.getCity());
            lo.setPhoneindicator(loc.getPhoneindicator());
            lo.setPostalcode(loc.getPostalcode());
            lo.setGeographicalArea(loc.getGeographicalArea());
            lo.setStatuts(loc.getStatuts());
            lo.setUser_id(pers);
            adress.add(lo);
        }
        pers.setAdres(adress);
        return personrepo.save(pers);
    }

    @Override
    public void delete(long id) {personrepo.deleteById(id);}

    @Override
    public List<Person> liste() {return personrepo.findAll();}
}
