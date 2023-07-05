package com.jas.erp.magasin.Repository;

import com.jas.erp.magasin.utils.ResultPrintSec;
import com.jas.erp.magasin.Entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SectionRepository extends JpaRepository<Section,Integer>, JpaSpecificationExecutor<Section> {

    @Query("SELECT new com.jas.erp.magasin.utils.ResultPrintSec(s.codec,s.manager,m.nom,s.description,s.creationDate,s.lastUpdate) FROM Section s  JOIN  s.magasin m")
    List<ResultPrintSec> findBySection();

    @Query("SELECT MAX(s.id) FROM Section s")
    Integer lastId();
}
