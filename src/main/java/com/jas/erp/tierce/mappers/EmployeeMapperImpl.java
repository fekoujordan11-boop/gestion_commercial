package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.model.Employee;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public Employee mapToEmployeeDTO(EmployeeDTO employeeDTO) {
        if ( employeeDTO == null ) {
            return null;
        }

        Employee employee = new Employee();

        employee.setId( employeeDTO.getId() );
        employee.setBirthday( employeeDTO.getBirthday() );
        employee.setFunction( employeeDTO.getFunction() );
        employee.setMonthSalary( employeeDTO.getMonthSalary() );
        employee.setNetSalary( employeeDTO.getNetSalary() );
        employee.setService( employeeDTO.getService() );
        employee.setSocialNumber( employeeDTO.getSocialNumber() );

        return employee;
    }

    @Override
    public EmployeeDTO mapToEmployee(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();

        employeeDTO.setId( employee.getId() );
        employeeDTO.setBirthday( employee.getBirthday() );
        employeeDTO.setFunction( employee.getFunction() );
        employeeDTO.setMonthSalary( employee.getMonthSalary() );
        employeeDTO.setNetSalary( employee.getNetSalary() );
        employeeDTO.setService( employee.getService() );
        employeeDTO.setSocialNumber( employee.getSocialNumber() );

        return employeeDTO;
    }
}
