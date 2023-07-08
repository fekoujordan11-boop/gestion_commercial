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

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/role")
@AllArgsConstructor
public class RolePersonController {

    private final RoleService roleService;
//
//    @GetMapping("/employee/{sortBy}/{tri}")
//    public List<ListeEmployee> listePersonEmployee(@PathVariable String sortBy,@PathVariable String tri){return roleService.listeEmployee(tri,sortBy);}
//
//    @GetMapping("/customer/{sortBy}/{tri}")
//    public List<ListeCustomer> listePersonCustomer(@PathVariable String sortBy, @PathVariable String tri){return roleService.listeCustomer(tri,sortBy);}
//
//     @GetMapping("/sales/{sortBy}/{tri}")
//    public List<ListeSales> listePersonSales(@PathVariable String sortBy, @PathVariable String tri){return roleService.listeSales(tri,sortBy);}
//
//      @GetMapping("/supplier/{sortBy}/{tri}")
//    public List<ListeSupplier> listePersonSuppliers(@PathVariable String sortBy, @PathVariable String tri){return roleService.listeSupplier(tri,sortBy);}

//    @GetMapping("/person/{roles}")
//    public List<RolePerson> listePerson(@PathVariable Roles roles){return roleService.listePerson(roles);}

    @PostMapping("/create")
    public ResponseEntity<RolePerson> create(@RequestBody RoleDTO roleDTO){
        return new ResponseEntity<>(roleService.create(roleDTO), HttpStatus.CREATED);
    }

    @GetMapping("/print/{role}")
    public String printPdf(HttpServletResponse response,@PathVariable Roles role) throws IOException {
        response.setContentType("application/pdf");
        return roleService.printPdf(response,role);
    }

 @GetMapping("/print/{defaultPerson}/{role}")
    public String printCostSupp(HttpServletResponse response, @PathVariable Roles role, @PathVariable DefaultPerson defaultPerson) throws IOException {
        response.setContentType("application/pdf");
        return roleService.printCostSupp(response,role,defaultPerson);
    }

    @GetMapping("/prints/{id}")
    public String printTiers(HttpServletResponse response,@PathVariable long id) throws IOException {
        response.setContentType("application/pdf");
        return roleService.printTiers(response,id);
    }


}
