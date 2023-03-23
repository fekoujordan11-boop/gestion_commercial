package com.jas.erp.produit.Repositories;


import com.jas.erp.produit.Models.Iventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Iventory,Long> {

}
