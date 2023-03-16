package com.gestion_commerciale.gestion_magasin.Repository;

import com.gestion_commerciale.gestion_magasin.Entity.StoreColumn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreColumnRepository extends JpaRepository<StoreColumn, Integer>, JpaSpecificationExecutor<StoreColumn> {
}
