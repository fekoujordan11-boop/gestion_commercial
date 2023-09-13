package com.jas.erp.PersonnalAccount.Controller;

import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("kyria")
public class PersonnalAccountController {

    private final PersonalAccountService personService;

    @PostMapping("account/add/{id}")
    public ResponseEntity<PersonalAccount> create(@PathVariable long id){return new ResponseEntity<>(personService.create(id), HttpStatus.CREATED);}
}
