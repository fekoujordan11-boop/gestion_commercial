package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractRepo extends JpaRepository<Contract,Long> {

    @Query("SELECT MAX(c.id) FROM Contract c")
    Long lastId();

}
