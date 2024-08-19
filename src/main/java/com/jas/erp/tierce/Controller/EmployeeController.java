package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Response.EmployeeResponse;
import com.jas.erp.tierce.Response.EmployeeUpdateResponse;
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

    @GetMapping("employee/{id}")
    public EmployeeResponse employeeById(@PathVariable long id) {return employeeService.employeeById(id);}

    @DeleteMapping("employee/{id}")
    public void delete(@PathVariable long id){employeeService.delete(id);}

    @GetMapping("employee/list")
    public List<EmployeeResponse> getAllEmployee(){return employeeService.AllEmployee();}

    @PostMapping("employee/create")
    public ResponseEntity<Employee> create(@RequestBody EmployeeDTO employeeDTO){
        return  new ResponseEntity<>(employeeService.create(employeeDTO), HttpStatus.CREATED);
    }

    @PutMapping("employee/update/{id}")
    public ResponseEntity<Employee> update(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long id){
        return  new ResponseEntity<>(employeeService.update(employeeDTO,id), HttpStatus.CREATED);
    }

    @PatchMapping("employe/updateStatus/emId/{id}")
    public ResponseEntity<EmployeeUpdateResponse> updateStatus(@RequestBody EmployeeDTO employeeDTO, @PathVariable long id){
        return new ResponseEntity<>(employeeService.updateStatus(employeeDTO,id),HttpStatus.OK);
    }

}
