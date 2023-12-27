package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.Utils.ListCompanyPerson;
import com.jas.erp.tierce.model.Company;
import com.jas.erp.tierce.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepo extends JpaRepository<Company, Long> {


//    @Query(value = "select cp.raisonSocial, pers from Company cp, Person pers where pers.company.id = cp.id")
//    @Query("select new com.jas.erp.tierce.Utils.ListCompanyPerson(cp.raisonSocial, pers) from Company cp, Person pers where pers.company.id = cp.id")
//    List<ListCompanyPerson> companyListPerson();

    @Query("select pers from Company cp, Person pers where pers.company.id = cp.id")
    List<Person> listPersonCompany();
}
