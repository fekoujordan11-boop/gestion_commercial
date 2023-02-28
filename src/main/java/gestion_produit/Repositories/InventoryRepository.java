package gestion_produit.Repositories;


import gestion_produit.Models.Iventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Iventory,Long> {

}
