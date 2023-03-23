package com.jas.erp.produit.Repositories;

import com.jas.erp.produit.Models.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LevelRepo extends JpaRepository<Level,Long> {
}
