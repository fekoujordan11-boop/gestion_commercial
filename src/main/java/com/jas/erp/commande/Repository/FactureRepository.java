package com.jas.erp.commande.Repository;


import com.jas.erp.commande.Models.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface FactureRepository extends JpaRepository<Facture,Integer>, JpaSpecificationExecutor<Facture> {
    @Query("SELECT MAX(f.inv_id) FROM Facture f")
    Integer lastId();
}
