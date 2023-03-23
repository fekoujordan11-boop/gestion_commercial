package com.jas.erp.produit.Repositories;

import com.jas.erp.produit.Models.Productline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductLineRepo extends JpaRepository<Productline,Long> {
}
