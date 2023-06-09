package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Long> {
}
