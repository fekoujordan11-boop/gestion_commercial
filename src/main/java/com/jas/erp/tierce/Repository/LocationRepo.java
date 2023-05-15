package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Employee;
import com.jas.erp.tierce.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationRepo extends JpaRepository<Location,Long> {
}
