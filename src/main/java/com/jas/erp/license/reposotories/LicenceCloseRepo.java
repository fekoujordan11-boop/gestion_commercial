package com.jas.erp.license.reposotories;


import com.jas.erp.license.models.LicenseClose;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LicenceCloseRepo extends JpaRepository<LicenseClose,Long> {
//
    List<LicenseClose> findAll(Specification<LicenseClose> specification);
}
