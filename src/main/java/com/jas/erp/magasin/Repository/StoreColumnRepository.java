package com.jas.erp.magasin.Repository;

import com.jas.erp.magasin.Entity.StoreColumn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreColumnRepository extends JpaRepository<StoreColumn, Integer>, JpaSpecificationExecutor<StoreColumn> {

    @Query("SELECT MAX(sc.col_id) FROM StoreColumn sc")
    int lastId();

}
