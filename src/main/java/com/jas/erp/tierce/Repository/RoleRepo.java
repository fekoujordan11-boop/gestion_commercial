package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.RolePerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<RolePerson,Long> {

    @Query(value = "SELECT * FROM RolePerson WHERE role=:role",nativeQuery = true)
    RolePerson findRole(Roles role);
}
