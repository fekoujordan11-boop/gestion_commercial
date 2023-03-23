package com.jas.erp.produit.Repositories;

import com.jas.erp.produit.Models.Unit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnitRepo extends JpaRepository<Unit,Long> {
}
