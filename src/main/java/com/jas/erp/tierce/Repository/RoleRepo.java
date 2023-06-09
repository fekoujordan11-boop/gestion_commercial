package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.tierce.model.RolePerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepo extends JpaRepository<RolePerson,Long> {

    @Query("SELECT rp FROM RolePerson rp ORDER BY rp.person.name")
    List<RolePerson> findAll();
}
