package com.jas.erp.tierce.Service.Implements;


import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.DTO.PersonDTO;

import com.jas.erp.tierce.Enums.*;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.Regime.*;


@Service
@AllArgsConstructor
public class PersonImpl implements PersonService {

    private final PersonRepo personrepo;
    private final MoralPersonService mpService;
    private final MoralPersonRepo moralPersonRepo;
    @Override
    public void initPerson() throws ParseException {
        MoralPerson mp = new MoralPerson();
        mp.setId(1L);
        mp.setRaisonSocial("JAS sarl");
        mp.setLogo("jas");
        mp.setNUI("qsqzaefze656qz6e85d");
        mp.setTaxPayerNumber("sq4d6s4d");
        mp.setTradeRegister("6qs69s7d");
        mp.setWebsite("wwww.jassarl.com");
        mp.setDescription("company");
        mp.setDevise(Devise.FCFA);
        mp.setCompanyType(CompanyType.PRIVE);
        mp.setCompanyCategory(CompanyCategory.SARL);
        mp.setRegime(SIMPLIFIE);
        mp.setTva(19.25);
        moralPersonRepo.save(mp);

        Person piers = new Person();
        piers.setId(1L);
        piers.setBankAccountNumber("1111144789");
        piers.setBankName("CCA");
        piers.setDescription("personal user");
        piers.setGender("MALE");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date date = sdf.parse("12/10/2023");
        piers.setId_CardDelivranceDate(date);
        piers.setIdCardDumber("154byfg");
        piers.setName("daneil");
        piers.setPrenoms("dani");
        piers.setIsCustomer(true);
        piers.setIsSupplier(true);
        piers.setDefaultPerson(DefaultPerson.MORALE);
        piers.setMoralPerson(mp);
        piers.setStatus(Statuts.DISABLED);
        personrepo.save(piers);

    }

    @Override
    public Person create(PersonDTO personDTO) {
        Person piers = new Person();
        piers.setStatus(Statuts.DISABLED);
        return getPerson(personDTO, piers);
    }

    @Override
    public Person update(PersonDTO personDTO) {
        Person piers = new Person();
        piers.setId(personDTO.getId());
        return getPerson(personDTO, piers);
    }

    private Person getPerson(PersonDTO personDTO, Person piers) {
        piers.setBankAccountNumber(personDTO.getBankAccountNumber());
        piers.setBankName(personDTO.getBankName());
        piers.setDescription(personDTO.getDescription());
        piers.setGender(personDTO.getGender());
        piers.setId_CardDelivranceDate(personDTO.getId_cardDeliveranceDate());
        piers.setIdCardDumber(personDTO.getIdCardDumber());
        piers.setName(personDTO.getName());
        piers.setPrenoms(personDTO.getPrenoms());
        piers.setIsCustomer(personDTO.getIsCustomer());
        piers.setIsSupplier(personDTO.getIsSupplier());
        piers.setDefaultPerson(personDTO.getDefaultPerson());
        if (personDTO.getDefaultPerson() == DefaultPerson.MORALE){
            MoralPerson mp = mpService.create(personDTO.getMoralPerson());
            piers.setMoralPerson(mp);
        }
        return personrepo.save(piers);
    }

    @Override
    public void delete(long id) {personrepo.deleteById(id);}

    @Override
    public Optional<Person> personById(long id) {return personrepo.findById(id);}

    @Override
    public List<Person> listPerson() {return personrepo.findAll();}

    @Override
    public Person updateStatus(PersonDTO personDTO, long id) {
        Person person = personrepo.findById(id).orElseThrow(EntityNotFoundException::new);
        person.setStatus(personDTO.getStatus());
        return personrepo.save(person);
    }

}
