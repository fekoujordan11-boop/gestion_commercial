package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PersonImpl implements PersonService {

    private final PersonRepo personrepo;
    private final EmployeeService emService;
    private final SalesRepresentativesService spService;
    private final SupplierService supService;
    private final CustomerService cusService;
    private final PersonalAccountService personalService;

    @Override
    public Person create(PersonDTO personDTO) {
        Person pers = new Person();
        pers.setBankAccountNumber(personDTO.getBankAccountNumber());
        pers.setBankName(personDTO.getBankName());
        pers.setCon_email(personDTO.getCon_email());
        pers.setCon_fixedPhoneNumber(personDTO.getCon_fixedPhoneNumber());
        pers.setCon_mobilePhoneNumber(personDTO.getCon_mobilePhoneNumber());
        pers.setCon_mobilePhoneNumber2(personDTO.getCon_mobilePhoneNumber2());
        pers.setProfessionnalEmail(personDTO.getProfessionalEmail());
        pers.setDescription(personDTO.getDescription());
        pers.setGender(personDTO.getGender());
        pers.setId_CardDelivranceDate(personDTO.getId_cardDeliveranceDate());
        pers.setIdCardDumber(personDTO.getIdCardDumber());
        pers.setName(personDTO.getName());
        pers.setPseudo(personDTO.getPseudo());
        pers.setStatuts(personDTO.getStatuts());

        List<Location> adress = new ArrayList<>();
        for (LocationDTO loc : personDTO.getAres()){
            Location lo = new Location();
            lo.setAddress(loc.getAddress());
            lo.setCity(loc.getCity());
            lo.setCountry(loc.getCountry());
            lo.setPhoneIndicator(loc.getPhoneIndicator());
            lo.setPostalCode(loc.getPostcode());
            lo.setGeographicalArea(loc.getGeographicalArea());
            lo.setStatuts(loc.getStatuts());
            lo.setUser_id(pers);
            adress.add(lo);
        }
        pers.setAdres(adress);

        pers.setRole(personDTO.getRole());
        switch (personDTO.getRole()) {
            case EMPLOYEE -> {
                Employee em = emService.create(personDTO.getJob());
                pers.setJob(em);
            }
            case SALESREPRESENTATIVE -> {
                SalesRepresentatives sp = spService.create(personDTO.getSales());
                pers.setSales(sp);
            }
            case SUPPLIER -> {
                Supplier sup = supService.create(personDTO.getSupplier());
                pers.setSupplier(sup);
            }
            case CUSTOMER -> {
                Customer cus = cusService.create(personDTO.getCustomer());
                pers.setCustomer(cus);
            }
            default -> throw new IllegalStateException("Unexpected value: " + personDTO.getRole());
        }
        PersonalAccount persA = personalService.create(personDTO.getPersonnalAccount());
        pers.setPersonalAccount(persA);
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
        pers.setProfessionnalEmail(personDTO.getProfessionalEmail());
        pers.setDescription(personDTO.getDescription());
        pers.setGender(personDTO.getGender());
        pers.setId_CardDelivranceDate(personDTO.getId_cardDeliveranceDate());
        pers.setIdCardDumber(personDTO.getIdCardDumber());
        pers.setName(personDTO.getName());
        pers.setPseudo(personDTO.getPseudo());
        pers.setStatuts(personDTO.getStatuts());

        List<Location> adress = new ArrayList<>();
        for (LocationDTO loc : personDTO.getAres()){
            Location lo = new Location();
            lo.setId(loc.getId());
            lo.setAddress(loc.getAddress());
            lo.setCity(loc.getCity());
            lo.setCountry(loc.getCountry());
            lo.setPhoneIndicator(loc.getPhoneIndicator());
            lo.setPostalCode(loc.getPostcode());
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
