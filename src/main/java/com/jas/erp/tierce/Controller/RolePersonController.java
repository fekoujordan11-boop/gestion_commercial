package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Service.RoleService;

import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@RequestMapping("/role")
@AllArgsConstructor
public class RolePersonController {
    private final RoleService roleService;

    @PostMapping("/create")
    public ResponseEntity<RolePerson> create(@RequestBody RoleDTO roleDTO){
        return new ResponseEntity<>(roleService.create(roleDTO), HttpStatus.CREATED);
    }

    @GetMapping("/print/{role}")
    public String printPdf(HttpServletResponse response,@PathVariable Roles role) throws IOException {
        response.setContentType("application/pdf");
        return roleService.printPdf(response,role);
    }

    @GetMapping("/prints/{id}")
    public String printTiers(HttpServletResponse response,@PathVariable long id) throws IOException {
        response.setContentType("application/pdf");
        return roleService.printTiers(response,id);
    }

}
