package com.gestion_commerciale.gestion_produit.Repositories;


import com.gestion_commerciale.gestion_produit.Models.Iventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Iventory,Long> {

}
