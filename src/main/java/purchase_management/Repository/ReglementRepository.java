package purchase_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import purchase_management.Models.Reglement;

@Repository
public interface ReglementRepository extends JpaRepository<Reglement,Integer> {
}
