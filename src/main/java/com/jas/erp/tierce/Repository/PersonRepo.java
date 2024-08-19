package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.Utils.ListeCustomer;
import com.jas.erp.tierce.Utils.ListeEmployee;
import com.jas.erp.tierce.Utils.ListeSales;
import com.jas.erp.tierce.Utils.ListeSupplier;
import com.jas.erp.tierce.model.Person;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface  PersonRepo extends JpaRepository<Person,Long>, JpaSpecificationExecutor<Person> {

    List<Person> findAll(Sort sort);

    @Query(value = "SELECT p FROM Person p where p.typePerson = :role")
    List<Person> findPersonByEmployee(TypePerson role);

    @Query(value = "SELECT p FROM Person p where p.typePerson = :role")
    List<Person> findPersonByCustomer(TypePerson role);

    @Query(value = "SELECT p,s FROM Person p, Supplier s where p.typePerson = :role")
    List<Person> findPersonBySupplier(TypePerson role);

    @Query(value = "SELECT p,sr FROM Person p, SalesRepresentatives sr where p.typePerson = :role")
    List<Person> findPersonBySales(TypePerson role);

    @Query(value = "SELECT p FROM Person p where p.typePerson = :role")
    List<Person> findPersonByTypePerson(TypePerson role);






}
