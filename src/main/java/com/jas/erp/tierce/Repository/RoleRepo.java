package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.Utils.*;
import com.jas.erp.tierce.model.RolePerson;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepo extends JpaRepository<RolePerson,Long> {

    @Query("SELECT rp FROM RolePerson rp")
    List<RolePerson> findAllRole();

    @Query(value = "SELECT new com.jas.erp.tierce.Utils.ListeEmployee(rp.role,p,e) FROM RolePerson rp JOIN rp.person p JOIN rp.job e")
    List<ListeEmployee> findAllByEmployee();

    @Query(value = "SELECT new com.jas.erp.tierce.Utils.ListeCustomer(rp.role,p,c) FROM RolePerson rp JOIN rp.person p JOIN rp.customer c")
    List<ListeCustomer> findAllByCustomer();

    @Query(value = "SELECT new com.jas.erp.tierce.Utils.ListeSales(rp.role,p,s) FROM RolePerson rp JOIN rp.person p JOIN rp.sales s")
    List<ListeSales> findAllBySales();

    @Query(value = "SELECT new com.jas.erp.tierce.Utils.ListeSupplier(rp.role,p,s) FROM RolePerson rp JOIN rp.person p JOIN rp.supplier s")
    List<ListeSupplier> findAllBySupplier();








}
