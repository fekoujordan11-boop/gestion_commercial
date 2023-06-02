package com.jas.erp.PersonnalAccount.Repository;


import com.jas.erp.PersonnalAccount.Model.AccountDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountDetailsRepo extends JpaRepository<AccountDetails,Long> {
}
