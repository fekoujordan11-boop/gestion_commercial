package com.jas.erp.commande.Repository;

import com.jas.erp.commande.Models.Reglement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReglementRepository extends JpaRepository<Reglement,Integer> {
}
