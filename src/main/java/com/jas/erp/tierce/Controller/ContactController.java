package com.jas.erp.tierce.Controller;


import com.jas.erp.tierce.DTO.ContactDTO;
import com.jas.erp.tierce.Service.ContactService;
import com.jas.erp.tierce.model.Contact;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("contact")
public class ContactController {

    private final ContactService contactService;

    @PostMapping("/add/{persId}")
    public ResponseEntity<Contact> add(@RequestBody ContactDTO contactDTO, @PathVariable long persId){
        return new ResponseEntity<>(contactService.add(contactDTO,persId), HttpStatus.CREATED);
    }

    @PutMapping("/up/{id}/{persId}")
    public ResponseEntity<Contact> update(@RequestBody ContactDTO contactDTO, @PathVariable long id, @PathVariable long persId){
        return new ResponseEntity<>(contactService.update(contactDTO,id,persId), HttpStatus.CREATED);
    }

}
