package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Response.EmployeeResponse;
import com.jas.erp.tierce.Response.EmployeeUpdateResponse;
import com.jas.erp.tierce.model.Employee;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class EmployeMappersImpl implements EmployeMappers {

    @Override
    public Employee mapToDTO(EmployeeDTO employeeDTO) {
        if ( employeeDTO == null ) {
            return null;
        }

        Employee employee = new Employee();

        employee.setId( employeeDTO.getId() );
        employee.setBirthday( employeeDTO.getBirthday() );
        employee.setFunction( employeeDTO.getFunction() );
        employee.setMonthSalary( employeeDTO.getMonthSalary() );
        employee.setNetSalary( employeeDTO.getNetSalary() );
        employee.setQuality( employeeDTO.getQuality() );
        employee.setService( employeeDTO.getService() );
        employee.setSocialNumber( employeeDTO.getSocialNumber() );
        employee.setStatus( employeeDTO.getStatus() );

        return employee;
    }

    @Override
    public Employee mapToUpdate(EmployeeDTO employeeDTO, Employee employee) {
        if ( employeeDTO == null ) {
            return employee;
        }

        employee.setBirthday( employeeDTO.getBirthday() );
        employee.setFunction( employeeDTO.getFunction() );
        employee.setMonthSalary( employeeDTO.getMonthSalary() );
        employee.setNetSalary( employeeDTO.getNetSalary() );
        employee.setQuality( employeeDTO.getQuality() );
        employee.setService( employeeDTO.getService() );
        employee.setSocialNumber( employeeDTO.getSocialNumber() );

        return employee;
    }

    @Override
    public EmployeeResponse mapToEntityResponse(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeResponse employeeResponse = new EmployeeResponse();

        employeeResponse.setId( employee.getId() );
        employeeResponse.setBirthday( employee.getBirthday() );
        employeeResponse.setFunction( employee.getFunction() );
        employeeResponse.setMonthSalary( employee.getMonthSalary() );
        employeeResponse.setNetSalary( employee.getNetSalary() );
        employeeResponse.setQuality( employee.getQuality() );
        employeeResponse.setService( employee.getService() );
        employeeResponse.setSocialNumber( employee.getSocialNumber() );
        employeeResponse.setStatus( employee.getStatus() );

        return employeeResponse;
    }

    @Override
    public EmployeeUpdateResponse mapToUpdateEntityResponse(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeUpdateResponse employeeUpdateResponse = new EmployeeUpdateResponse();

        employeeUpdateResponse.setId( employee.getId() );
        employeeUpdateResponse.setBirthday( employee.getBirthday() );
        employeeUpdateResponse.setFunction( employee.getFunction() );
        employeeUpdateResponse.setMonthSalary( employee.getMonthSalary() );
        employeeUpdateResponse.setNetSalary( employee.getNetSalary() );
        employeeUpdateResponse.setQuality( employee.getQuality() );
        employeeUpdateResponse.setService( employee.getService() );
        employeeUpdateResponse.setSocialNumber( employee.getSocialNumber() );
        employeeUpdateResponse.setStatus( employee.getStatus() );

        return employeeUpdateResponse;
    }

    @Override
    public Employee mapToResponse(EmployeeResponse employeeResponse) {
        if ( employeeResponse == null ) {
            return null;
        }

        Employee employee = new Employee();

        employee.setId( employeeResponse.getId() );
        employee.setBirthday( employeeResponse.getBirthday() );
        employee.setFunction( employeeResponse.getFunction() );
        employee.setMonthSalary( employeeResponse.getMonthSalary() );
        employee.setNetSalary( employeeResponse.getNetSalary() );
        employee.setQuality( employeeResponse.getQuality() );
        employee.setService( employeeResponse.getService() );
        employee.setSocialNumber( employeeResponse.getSocialNumber() );
        employee.setStatus( employeeResponse.getStatus() );

        return employee;
    }
}
