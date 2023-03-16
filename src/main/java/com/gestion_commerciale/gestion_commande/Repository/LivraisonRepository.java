package com.gestion_commerciale.gestion_commande.Repository;


import com.gestion_commerciale.gestion_commande.Models.Livraison;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivraisonRepository extends JpaRepository<Livraison,Integer> {
}
