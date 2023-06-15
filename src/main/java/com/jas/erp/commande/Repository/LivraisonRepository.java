package com.jas.erp.commande.Repository;

import com.jas.erp.commande.Models.Livraison;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LivraisonRepository extends JpaRepository<Livraison,Integer> {
    @Query("SELECT MAX(l.id) FROM Livraison l")
    Integer lastId();
}
