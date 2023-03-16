package com.gestion_commerciale.gestion_magasin.Repository;

import com.gestion_commerciale.gestion_magasin.Entity.Magasin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MagasinRepository extends JpaRepository<Magasin,Integer>, JpaSpecificationExecutor<Magasin> {
//    @Query(value = "SELECT magasin.str_nom FROM magasin INNER JOIN section ON section.magasin = magasin.str_id",nativeQuery = true)
//    List<Magasin> findbyprints();
}
