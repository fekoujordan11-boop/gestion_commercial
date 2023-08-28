package com.jas.erp.tierce.Service;


import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    Employee create(EmployeeDTO employeeDTO);
    Employee update(EmployeeDTO employeeDTO);
    Optional<Employee> employeById(long id);
    List<Employee> AllEmploye();
    void delete(long id);
    Employee updateStatus(EmployeeDTO employeeDTO, long id);
}
