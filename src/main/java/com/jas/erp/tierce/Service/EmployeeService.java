package com.jas.erp.tierce.Service;


import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Response.EmployeeResponse;
import com.jas.erp.tierce.Response.EmployeeUpdateResponse;
import com.jas.erp.tierce.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    Employee create(EmployeeDTO employeeDTO);
    Employee update(EmployeeDTO employeeDTO, Long id);
    EmployeeResponse employeeById(long id);
    List<EmployeeResponse> AllEmployee();
    void delete(long id);
    EmployeeUpdateResponse updateStatus(EmployeeDTO employeeDTO, long id);
}
