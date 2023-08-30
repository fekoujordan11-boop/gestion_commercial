package com.jas.erp.tierce.Controller;


import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.Service.ContactService;
import com.jas.erp.tierce.model.Contact;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/kyria")
public class ContactController {

    private final ContactService contactService;

    @DeleteMapping("contact/del/{id}")
    public void deleteContact(@PathVariable long id) {contactService.delete(id);}

    @GetMapping("contact/{id}")
    public Optional<Contact> contactById(@PathVariable long id) {return contactService.contactById(id);}

    @GetMapping("contact/list")
    public List<Contact> listContact() {return contactService.listContact();}

    @PostMapping("contact/add/{persId}")
    public ResponseEntity<Contact> add(@RequestBody ContactDTO contactDTO, @PathVariable long persId){
        return new ResponseEntity<>(contactService.add(contactDTO,persId), HttpStatus.CREATED);
    }

    @PutMapping("contact/up/{id}/{persId}")
    public ResponseEntity<Contact> update(@RequestBody ContactDTO contactDTO, @PathVariable long id, @PathVariable long persId){
        return new ResponseEntity<>(contactService.update(contactDTO,id,persId), HttpStatus.CREATED);
    }

}
