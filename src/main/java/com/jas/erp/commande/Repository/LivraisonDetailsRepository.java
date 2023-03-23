package com.jas.erp.commande.Repository;


import com.jas.erp.commande.Models.LivraisonDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface LivraisonDetailsRepository extends JpaRepository<LivraisonDetails,Integer>, JpaSpecificationExecutor<LivraisonDetails> {
}
