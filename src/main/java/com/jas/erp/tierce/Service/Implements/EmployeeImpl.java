package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.EmployeeDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.EmployeeRepo;
import com.jas.erp.tierce.Service.EmployeeService;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.Statuts.DISABLED;

@Service
@AllArgsConstructor
public class EmployeeImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;

    @Override
    public Employee create(EmployeeDTO employeeDTO) {

        Employee em = new Employee();
        em.setBirthday(employeeDTO.getBirthday());
        em.setFunction(employeeDTO.getFunction());
        em.setMonthSalary(employeeDTO.getMonthSalary());
        em.setNetSalary(employeeDTO.getNetSalary());
        em.setQualité(employeeDTO.getQualite());
        em.setService(employeeDTO.getService());
        em.setSocialNumber(employeeDTO.getSocialNumber());
        em.setStatuts(DISABLED);
        return employeeRepo.save(em);
    }

    @Override
    public Employee update(EmployeeDTO employeeDTO) {

        Employee em = new Employee();

        em.setId(employeeDTO.getId());
        em.setBirthday(employeeDTO.getBirthday());
        em.setFunction(employeeDTO.getFunction());
        em.setMonthSalary(employeeDTO.getMonthSalary());
        em.setNetSalary(employeeDTO.getNetSalary());
        em.setQualité(employeeDTO.getQualite());
        em.setService(employeeDTO.getService());
        em.setSocialNumber(employeeDTO.getSocialNumber());

        return employeeRepo.save(em);
    }

    @Override
    public Optional<Employee> employeById(long id) {return employeeRepo.findById(id);}

    @Override
    public List<Employee> AllEmploye() {return employeeRepo.findAll();}

    @Override
    public void delete(long id) {employeeRepo.deleteById(id);}

    @Override
    public Employee updateStatus(EmployeeDTO employeeDTO, long id) {
        Employee em = employeeRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        em.setStatuts(employeeDTO.getStatuts());
        return employeeRepo.save(em);
    }
}
