package com.gestion_commerciale.gestion_produit.Repositories;

import com.gestion_commerciale.gestion_produit.Models.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LevelRepo extends JpaRepository<Level,Long> {
}
