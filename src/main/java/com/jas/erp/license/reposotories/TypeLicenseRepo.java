package com.jas.erp.license.reposotories;



import com.jas.erp.license.models.TypeLicense;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TypeLicenseRepo extends JpaRepository<TypeLicense,Long> {
    List<TypeLicense> findAll(Specification<TypeLicense> specification);
    //
}
