package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.Path;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("employe/{id}")
    public Optional<Employee> employeById(long id) {return employeeService.employeById(id);}

    @DeleteMapping("employe/{id}")
    public void delete(@PathVariable long id){employeeService.delete(id);}

    @GetMapping("employe/list")
    public List<Employee> liste(){return employeeService.AllEmploye();}

    @PostMapping("employe/create")
    public ResponseEntity<Employee> create(@RequestBody EmployeeDTO employeeDTO){
        return  new ResponseEntity<>(employeeService.create(employeeDTO), HttpStatus.CREATED);
    }

    @PutMapping("employe/update")
    public ResponseEntity<Employee> update(@RequestBody EmployeeDTO employeeDTO){
        return  new ResponseEntity<>(employeeService.update(employeeDTO), HttpStatus.CREATED);
    }

    @PatchMapping("employe/updateStatus/emId/{id}")
    public ResponseEntity<Employee> updateStatus(@RequestBody EmployeeDTO employeeDTO, @PathVariable long id){
        return new ResponseEntity<>(employeeService.updateStatus(employeeDTO,id),HttpStatus.OK);
    }

}
