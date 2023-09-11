package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Utils.ListeCustomer;
import com.jas.erp.tierce.Utils.ListeEmployee;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Service.RoleService;

import com.jas.erp.tierce.Utils.ListeSales;
import com.jas.erp.tierce.Utils.ListeSupplier;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class RolePersonController {

    private final RoleService roleService;

//    @GetMapping("role/person/{roles}")
//    public List<Object> listePerson(@PathVariable Roles roles){return roleService.listePerson(roles);}

    @GetMapping( "role/person")
    public List<RolePerson> listeAllByPerson(){return roleService.listeAllByPerson();}

    @PostMapping("role/create")
    public ResponseEntity<RolePerson> create(@RequestPart RoleDTO roleDTO, @RequestPart MultipartFile logo){
        return new ResponseEntity<>(roleService.create(roleDTO,logo), HttpStatus.CREATED);
    }

    @GetMapping("role/print/{role}")
    public void printPdf(HttpServletResponse response,@PathVariable Roles role) throws IOException {
        roleService.printPdf(response,role);
    }

// @GetMapping("role/print/{defaultPerson}/{role}")
//    public void printCostSupp(HttpServletResponse response, @PathVariable Roles role, @PathVariable DefaultPerson defaultPerson) throws IOException {
//         roleService.printCostSupp(response,role,defaultPerson);
//    }
//
//    @GetMapping("role/prints/{id}")
//    public void printTiers(HttpServletResponse response,@PathVariable long id) throws IOException {
//        roleService.printTiers(response,id);
//    }


}
