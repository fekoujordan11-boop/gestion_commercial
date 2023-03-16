package com.gestion_commerciale.gestion_commande.Repository;


import com.gestion_commerciale.gestion_commande.Models.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandeRepository extends JpaRepository<Commande,Integer>, JpaSpecificationExecutor<Commande> {
}
