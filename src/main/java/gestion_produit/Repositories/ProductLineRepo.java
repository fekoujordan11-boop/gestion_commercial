package gestion_produit.Repositories;

import gestion_produit.Models.Productline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductLineRepo extends JpaRepository<Productline,Long> {
}
