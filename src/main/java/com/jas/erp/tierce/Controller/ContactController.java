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

    @PostMapping("contact/add/{personId}")
    public ResponseEntity<Contact> add(@RequestBody ContactDTO contactDTO, @PathVariable long personId){
        return new ResponseEntity<>(contactService.add(contactDTO,personId), HttpStatus.CREATED);
    }

    @PutMapping("contact/up/{id}/{personId}")
    public ResponseEntity<Contact> update(@RequestBody ContactDTO contactDTO, @PathVariable long id, @PathVariable long personId){
        return new ResponseEntity<>(contactService.update(contactDTO,id,personId), HttpStatus.CREATED);
    }

    @PatchMapping("contact/changeStatus/{personId}")
    public ResponseEntity<Contact> updateStatus(@PathVariable long personId, @RequestBody ContactDTO contactDTO){
        return new ResponseEntity<>(contactService.changeStatus(personId,contactDTO), HttpStatus.CREATED);
    }

}
