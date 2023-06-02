package com.jas.erp.PersonnalAccount.Repository;


import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalAccountRepo extends JpaRepository<PersonalAccount,Long> {

    @Query("SELECT MAX(pa.id) FROM PersonalAccount  pa")
    Long lastId();
}
