package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Response.EmployeeResponse;
import com.jas.erp.tierce.Response.EmployeeUpdateResponse;
import com.jas.erp.tierce.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface EmployeMappers {

    Employee mapToDTO(EmployeeDTO employeeDTO);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Employee mapToUpdate(EmployeeDTO employeeDTO, @MappingTarget Employee employee);
    EmployeeResponse mapToEntityResponse(Employee employee);

    EmployeeUpdateResponse mapToUpdateEntityResponse(Employee employee);

    Employee mapToResponse(EmployeeResponse employeeResponse);


}
