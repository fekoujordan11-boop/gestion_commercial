package purchase_management.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import purchase_management.Models.Livraison;

@Repository
public interface LivraisonRepository extends JpaRepository<Livraison,Integer> {
}
