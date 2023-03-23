package com.jas.erp.commande.Repository;


import com.jas.erp.commande.Models.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface FactureRepository extends JpaRepository<Facture,Integer>, JpaSpecificationExecutor<Facture> {
}
