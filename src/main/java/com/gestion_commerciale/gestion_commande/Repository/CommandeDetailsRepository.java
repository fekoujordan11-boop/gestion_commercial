package com.gestion_commerciale.gestion_commande.Repository;



import com.gestion_commerciale.gestion_commande.Models.CommandeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandeDetailsRepository extends JpaRepository<CommandeDetails,Integer>, JpaSpecificationExecutor<CommandeDetails> {
}
