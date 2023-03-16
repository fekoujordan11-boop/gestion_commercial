package com.gestion_commerciale.gestion_magasin.Repository;


import com.gestion_commerciale.gestion_magasin.DTO.Resultprintlev;
import com.gestion_commerciale.gestion_magasin.Entity.StoreLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface StoreLevelRepository extends JpaRepository<StoreLevel,Integer> {

    @Query(value = "SELECT store_level.stl_code, store_level.stl_datecreation, " +
            "store_level.stl_description, store_level.stl_lastupdate, " +
            "store_level.stl_nombre, store_column.col_code " +
            "FROM store_level " +
            "INNER JOIN store_column ON store_level.storecol =  store_column.col_id",nativeQuery = true)
    List<Map<String, Object>> findbyprint();


    @Query("SELECT new com.gestion_commerciale.gestion_magasin.DTO.Resultprintlev " +
            "(l.stl_code, l.stl_datecreation,l.stl_description, l.stl_lastupdate,l.stl_nombre, c.col_code) " +
            "FROM StoreLevel l JOIN l.storeColumn c ")
    List<Resultprintlev> findbylevel();
}
