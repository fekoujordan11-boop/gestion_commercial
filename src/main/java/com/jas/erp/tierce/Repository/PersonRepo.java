package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepo extends JpaRepository<Person,Long>, JpaSpecificationExecutor<Person> {

    @Query("SELECT p FROM Person p ORDER BY p.name ASC ")
    List<Person> findAll();
}
