package com.jas.erp.base.repository;

import com.jas.erp.base.model.BaseCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BaseCompanyRepo extends JpaRepository<BaseCompany,Long> {
}
