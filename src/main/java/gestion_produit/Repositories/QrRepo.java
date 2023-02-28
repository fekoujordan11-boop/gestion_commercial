package gestion_produit.Repositories;

import gestion_produit.Models.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QrRepo extends JpaRepository<QrCode,Long> {
}
