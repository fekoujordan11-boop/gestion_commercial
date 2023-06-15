package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.Repository.PersonRepo;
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
import java.util.List;

import static com.itextpdf.kernel.pdf.PdfName.Sort;

@RestController
@RequestMapping("/person")
@AllArgsConstructor
public class PersonController {
    private final PersonService personService;
    private final PersonRepo personRepo;

    @DeleteMapping("{id}")
    public void delete(@PathVariable  long id) {personService.delete(id);}

    @GetMapping("/{sort}")
    public List<Person> liste(@PathVariable String sort){return personService.liste(sort);}

    @PostMapping("/create")
    public ResponseEntity<Person> create(@RequestBody PersonDTO personDTO){
        return new ResponseEntity<>(personService.create(personDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Person> update(@RequestBody PersonDTO personDTO){
        return new ResponseEntity<>(personService.update(personDTO), HttpStatus.CREATED);
    }

    @GetMapping("/filter")
    public List<Person> Filter(@RequestParam(value = "name",required = false) String name,
                               @RequestParam(value = "pseudo",required = false) String pseudo,
                               @RequestParam(value = "description",required = false) String description){
        Specification<Person> specification = PersonSpec.getSpec(name,pseudo,description);
        return personRepo.findAll(specification);
    }

    @GetMapping("/search")
    public List<Person> search(@RequestParam(value = "name", required = false) String name,
                                 @RequestParam(value = "pseudo", required = false) String pseudo) {
        Specification<Person> specification = Specification.where(PersonSpec.hasName(name).or(PersonSpec.hasPseudo(pseudo)));
        return personRepo.findAll(specification);
    }

}
