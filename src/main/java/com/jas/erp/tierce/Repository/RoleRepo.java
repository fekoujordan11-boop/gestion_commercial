package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.model.RolePerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepo extends JpaRepository<RolePerson,Long> {

    @Query(value = "SELECT rp.person.name,rp.person.pseudo," +
            "rp.person.bankName,rp.person.gender" +
            ",rp.customer.moral_person.acronym," +
            "rp.customer.moral_person.companyType," +
            "rp.customer.moral_person.companyCategory," +
            "rp.customer.moral_person.description,rp.role,rp.sales " +
            "FROM RolePerson rp, Person, Customer WHERE rp.role=:role")
    List<RolePerson> findRole(Roles role);
}
