package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.model.Employee;



public interface EmployeeMapper {
    Employee mapToEmployeeDTO(EmployeeDTO employeeDTO);
    EmployeeDTO mapToEmployee(Employee employee);
}
