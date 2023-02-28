package gestion_produit.Repositories;

import gestion_produit.Models.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MediaRepository extends JpaRepository<Media,Long> {

   // Optional<Media> findById(Media media);
}
