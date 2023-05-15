package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Contract;
import com.jas.erp.tierce.model.Employee;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {

}
