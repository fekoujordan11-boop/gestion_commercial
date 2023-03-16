package com.gestion_commerciale.gestion_magasin.Repository;

import com.gestion_commerciale.gestion_magasin.DTO.ResultPrintsec;
import com.gestion_commerciale.gestion_magasin.Entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface SectionRepository extends JpaRepository<Section,Integer>, JpaSpecificationExecutor<Section> {

    @Query(value = "SELECT magasin.str_nom,section.sec_code,section.sec_creationdate," +
            "section.sec_description,section.sec_lastupdate,section.sec_manager,section.magasin " +
            "FROM section INNER JOIN magasin ON section.magasin = magasin.str_id",nativeQuery = true)
    List<Map<String, Object>> findbyprint();

    @Query("SELECT new com.gestion_commerciale.gestion_magasin.DTO.ResultPrintsec " +
            "(s.sec_code,s.sec_manager,m.str_nom,s.sec_description,s.sec_creationdate,s.sec_lastupdate) " +
            "FROM Section s  JOIN  s.magasin m")
    List<ResultPrintsec> findbysection();
}
