package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
@AllArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id){employeeService.delete(id);}
    @GetMapping
    public List<Employee> liste(){return employeeService.Allemploye();}

    @PostMapping("/create")
    public ResponseEntity<Employee> create(@RequestBody EmployeeDTO employeeDTO){
        return  new ResponseEntity<>(employeeService.create(employeeDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Employee> update(@RequestBody EmployeeDTO employeeDTO){
        return  new ResponseEntity<>(employeeService.update(employeeDTO), HttpStatus.CREATED);
    }

}
