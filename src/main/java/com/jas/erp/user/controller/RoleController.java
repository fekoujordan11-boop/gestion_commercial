package com.jas.erp.user.controller;



import com.jas.erp.user.DTO.RoleDTO;
import com.jas.erp.user.model.Roles;
import com.jas.erp.user.service.services.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")

public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/getAllRole")
    public List<Roles> getAllRole(){
        return roleService.getAllRole();
    }

    @PostMapping("create")
    public ResponseEntity<Roles> createRole(@RequestBody RoleDTO roleDTO){
       return new ResponseEntity<>(roleService.createNewRole(roleDTO), HttpStatus.CREATED);
    }
}
