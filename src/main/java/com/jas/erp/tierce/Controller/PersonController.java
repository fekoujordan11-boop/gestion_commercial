package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.Service.PersonService;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
@AllArgsConstructor
public class PersonController {
    private final PersonService personService;

    @DeleteMapping("{id}")
    public void delete(@PathVariable  long id) {personService.delete(id);}

    @GetMapping
    public List<Person> liste() {return personService.liste();}

}
