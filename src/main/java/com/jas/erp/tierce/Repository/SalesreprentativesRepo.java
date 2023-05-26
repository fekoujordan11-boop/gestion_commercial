package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.SalesRepresentatives;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.Date;

@Repository
public interface SalesreprentativesRepo extends JpaRepository<SalesRepresentatives,Long> {

    @Query("SELECT MAX(sp.id) FROM SalesRepresentatives sp")
    Long lastId();
}
