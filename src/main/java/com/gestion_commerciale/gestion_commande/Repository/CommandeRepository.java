package purchase_management.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import purchase_management.Models.Commande;

@Repository
public interface CommandeRepository extends JpaRepository<Commande,Integer>, JpaSpecificationExecutor<Commande> {
}
