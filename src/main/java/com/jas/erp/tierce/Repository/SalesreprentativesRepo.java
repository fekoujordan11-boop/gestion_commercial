package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.SalesRepresentatives;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesreprentativesRepo extends JpaRepository<SalesRepresentatives,Long> {
}
