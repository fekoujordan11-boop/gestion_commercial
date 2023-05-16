package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Repository.EmployeeRepo;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;

    @Override
    public Employee create(EmployeeDTO employeeDTO) {
        return null;
    }

    @Override
    public Employee update(EmployeeDTO employeeDTO) {
        return null;
    }

    @Override
    public List<Employee> Allemploye() {return employeeRepo.findAll();}

    @Override
    public void delete(long id) {employeeRepo.deleteById(id);}
}
