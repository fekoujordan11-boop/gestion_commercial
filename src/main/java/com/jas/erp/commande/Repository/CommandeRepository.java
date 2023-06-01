package com.jas.erp.commande.Repository;


import com.jas.erp.commande.Models.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandeRepository extends JpaRepository<Commande,Integer>, JpaSpecificationExecutor<Commande> {

    @Query("SELECT MAX(c.ord_id) FROM Commande c")
    Integer lastId();
}
