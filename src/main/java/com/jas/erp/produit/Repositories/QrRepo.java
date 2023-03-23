package com.jas.erp.produit.Repositories;

import com.jas.erp.produit.Models.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QrRepo extends JpaRepository<QrCode,Long> {
}
