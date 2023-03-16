package com.gestion_commerciale.gestion_commande.Repository;


import com.gestion_commerciale.gestion_commande.Models.LivraisonDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface LivraisonDetailsRepository extends JpaRepository<LivraisonDetails,Integer>, JpaSpecificationExecutor<LivraisonDetails> {
}
