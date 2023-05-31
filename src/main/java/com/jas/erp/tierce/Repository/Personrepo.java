package com.jas.erp.tierce.Repository;

import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface Personrepo extends JpaRepository<Person,Long>, JpaSpecificationExecutor<Person> {
}
