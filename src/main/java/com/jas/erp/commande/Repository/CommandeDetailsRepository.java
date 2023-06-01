package com.jas.erp.commande.Repository;



import com.jas.erp.commande.Models.CommandeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandeDetailsRepository extends JpaRepository<CommandeDetails,Integer>, JpaSpecificationExecutor<CommandeDetails> {
    @Query("SELECT MAX(cd.ood_id) FROM CommandeDetails cd")
    Integer lastId();
}
