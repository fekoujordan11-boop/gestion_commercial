package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Response.PersonResponse;
import com.jas.erp.tierce.Response.PersonUpdateResponse;
import com.jas.erp.tierce.Service.Implements.PersonImpl;
import com.jas.erp.tierce.Service.PersonService;
import com.jas.erp.tierce.Specification.PersonSpec;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.validation.Valid;
import java.text.ParseException;
import java.util.List;
import java.util.Optional;

import static com.itextpdf.kernel.pdf.PdfName.Sort;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class PersonController {
    private final PersonService personService;
    private final PersonRepo personRepo;



    @GetMapping("person/list")
    public List<Person> listPerson(){return personService.listPerson();}

    @GetMapping("person/personByRole/{typePerson}")
    public List<Person> listPersonByRole(@PathVariable TypePerson typePerson){return personService.allPersonByType(typePerson);}

    @GetMapping("/person/{id}")
    public PersonResponse personById(@PathVariable long id){return personService.personById(id);}

    @DeleteMapping("person/{id}")
    public void delete(@PathVariable  long id) {personService.delete(id);}

    @PostMapping("person/create")
    public ResponseEntity<Person> create(@RequestBody @Valid PersonDTO personDTO){
        return new ResponseEntity<>(personService.create(personDTO), HttpStatus.CREATED);
    }

    @PutMapping("person/update/{id}")
    public ResponseEntity<PersonUpdateResponse> update(@RequestPart @Valid PersonDTO personDTO, @PathVariable Long id){
        return new ResponseEntity<>(personService.update(personDTO, id), HttpStatus.CREATED);
    }

    @PatchMapping("person/updateStatus/perId/{id}")
    public ResponseEntity<Person> updateStatus(@RequestBody @Valid PersonDTO personDTO, @PathVariable long id){
        return new ResponseEntity<>(personService.updateStatus(personDTO,id),HttpStatus.OK);
    }

    @GetMapping("person/filter")
    public List<Person> Filter(@RequestParam(value = "name",required = false) String name,
                               @RequestParam(value = "pseudo",required = false) String pseudo,
                               @RequestParam(value = "description",required = false) String description){
        Specification<Person> specification = PersonSpec.getSpec(name,pseudo,description);
        return personRepo.findAll(specification);
    }

    @GetMapping("person/search")
    public List<Person> search(@RequestParam(value = "name", required = false) String name,
                                 @RequestParam(value = "pseudo", required = false) String pseudo) {
        Specification<Person> specification = Specification.where(PersonSpec.hasName(name).or(PersonSpec.hasPseudo(pseudo)));
        return personRepo.findAll(specification);
    }

}
