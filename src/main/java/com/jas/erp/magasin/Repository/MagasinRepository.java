package com.jas.erp.magasin.Repository;

import com.jas.erp.magasin.Entity.Magasin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MagasinRepository extends JpaRepository<Magasin,Integer>, JpaSpecificationExecutor<Magasin> {
//    @Query(value = "SELECT magasin.str_nom FROM magasin INNER JOIN section ON section.magasin = magasin.str_id",nativeQuery = true)
//    List<Magasin> findbyprints();

    @Query("SELECT MAX(m.str_id) FROM Magasin m")
    int lastId();
}
