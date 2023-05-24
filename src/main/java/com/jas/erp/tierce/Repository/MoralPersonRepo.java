package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.MoralPerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MoralPersonRepo extends JpaRepository<MoralPerson,Long> {
}
