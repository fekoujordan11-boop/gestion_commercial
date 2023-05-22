package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractRepo extends JpaRepository<Contract,Long> {

    @Query("SELECT MAX(c.id) FROM Contract c")
    long lastId();
    @Query("select c.id from Contract c where c.id=1")
    long first();
}
