package com.jas.erp.magasin.Repository;


import com.jas.erp.magasin.utils.ResultPrintLev;
import com.jas.erp.magasin.Entity.StoreLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreLevelRepository extends JpaRepository<StoreLevel,Integer> {

    @Query("SELECT new com.jas.erp.magasin.utils.ResultPrintLev " +
            "(l.codeL, l.dateCreation,l.description, l.lastUpdate,l.number, c.codeS) " +
            "FROM StoreLevel l JOIN l.storeColumn c ")
    List<ResultPrintLev> findByLevel();

    @Query("SELECT MAX(sl.id) FROM StoreLevel sl")
    Integer lastId();
}
