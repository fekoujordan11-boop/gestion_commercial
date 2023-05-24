package com.jas.erp.tierce.Service;

import com.jas.erp.produit.Models.Product;
import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee create(EmployeeDTO employeeDTO);
    Employee update(EmployeeDTO employeeDTO);
    List<Employee> Allemploye();
    void delete(long id);
}
