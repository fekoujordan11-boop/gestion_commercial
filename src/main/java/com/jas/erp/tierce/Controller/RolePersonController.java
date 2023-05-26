package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.PersonDTO;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Service.RoleService;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/role")
@AllArgsConstructor
public class RolePersonController {
    private final RoleService roleService;

    @PostMapping("/create")
    public ResponseEntity<RolePerson> create(@RequestBody RoleDTO roleDTO, PersonDTO personDTO){
        return new ResponseEntity<>(roleService.create(roleDTO,personDTO), HttpStatus.CREATED);
    }

}
