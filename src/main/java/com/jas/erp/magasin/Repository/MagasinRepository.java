package com.jas.erp.magasin.Repository;

import com.jas.erp.magasin.Entity.Magasin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MagasinRepository extends JpaRepository<Magasin,Integer>, JpaSpecificationExecutor<Magasin> {

    @Query("SELECT MAX(m.id) FROM Magasin m")
    Integer lastId();
}
