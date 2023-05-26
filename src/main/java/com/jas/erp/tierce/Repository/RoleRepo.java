package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.RolePerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<RolePerson,Long> {
}
