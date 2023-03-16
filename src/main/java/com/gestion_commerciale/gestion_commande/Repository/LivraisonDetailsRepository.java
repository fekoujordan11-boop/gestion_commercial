package purchase_management.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import purchase_management.Models.LivraisonDetails;

@Repository
public interface LivraisonDetailsRepository extends JpaRepository<LivraisonDetails,Integer>, JpaSpecificationExecutor<LivraisonDetails> {
}
