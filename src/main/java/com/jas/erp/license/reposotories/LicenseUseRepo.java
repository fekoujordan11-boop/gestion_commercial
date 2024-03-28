package com.jas.erp.license.reposotories;


import com.jas.erp.license.models.LicenseUse;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LicenseUseRepo extends JpaRepository<LicenseUse,Long> {
    //
    List<LicenseUse> findAll(Specification<LicenseUse> specification);
}
