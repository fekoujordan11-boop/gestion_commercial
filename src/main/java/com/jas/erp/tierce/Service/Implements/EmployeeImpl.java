package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.EmployeeDTO;

import com.jas.erp.tierce.Mappers.EmployeMappers;
import com.jas.erp.tierce.Repository.EmployeeRepo;
import com.jas.erp.tierce.Response.EmployeeResponse;
import com.jas.erp.tierce.Response.EmployeeUpdateResponse;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


import javax.transaction.Transactional;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

import static com.jas.erp.tierce.Enums.Statuts.ACTIVE;


@Service
@AllArgsConstructor
@Transactional
public class EmployeeImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;

    private final EmployeMappers employeMappers;

    @Override
    public Employee create(@Valid EmployeeDTO employeeDTO) {
        Employee employee = employeMappers.mapToDTO(employeeDTO);
        employee.setStatus(ACTIVE);
        return employeeRepo.save(employee);
    }

    @Override
    public Employee update(@Valid EmployeeDTO employeeDTO, Long id) {
        Employee employee = findByID(id);
        employeMappers.mapToUpdate(employeeDTO,employee);
        return employeeRepo.save(employee);
    }

    @Override
    public EmployeeResponse employeeById(long id) {
        Employee employee = findByID(id);
        return employeMappers.mapToEntityResponse(employee);
    }

    @Override
    public List<EmployeeResponse> AllEmployee() {
        List<Employee> allEmployee = employeeRepo.findAll();
        return allEmployee.stream().map(employeMappers::mapToEntityResponse).collect(Collectors.toList());
    }

    @Override
    public void delete(long id) {employeeRepo.deleteById(id);}

    @Override
    public EmployeeUpdateResponse updateStatus(EmployeeDTO employeeDTO, long id) {
        Employee employee = findByID(id);
        employee.setStatus(employeeDTO.getStatus());
        employeeRepo.save(employee);
        return employeMappers.mapToUpdateEntityResponse(employee);
    }

    private Employee findByID(Long id ){return employeeRepo.findById(id).orElseThrow(() -> new ApiRequestException("employee not found"));}
}
