package com.jas.erp.repositories;


import com.jas.erp.models.Iventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Iventory,Long> {

}
