package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.model.Employee;
import org.mapstruct.Mapper;

@Mapper
public interface EmployeeMapper {
    Employee mapToEmployeeDTO(EmployeeDTO employeeDTO);
    EmployeeDTO mapToEmployee(Employee employee);
}
