package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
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
}
