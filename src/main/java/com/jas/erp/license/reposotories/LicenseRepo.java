package com.jas.erp.license.reposotories;


import com.jas.erp.license.models.License;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LicenseRepo extends JpaRepository<License,Long> {
    //
    List<License> findAll(Specification<License> specification);
    @Query(value = "SELECT vm FROM license vm WHERE vm.statut='ACTIVATED' AND vm.company_id=:companyID ORDER BY vm.timestamp DESC",nativeQuery = true)
    License findLicenseActiveCompany(Long companyID);
}
