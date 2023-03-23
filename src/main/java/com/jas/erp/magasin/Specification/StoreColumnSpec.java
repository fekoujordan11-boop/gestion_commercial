package com.jas.erp.magasin.Specification;

import com.jas.erp.magasin.Entity.StoreColumn;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class StoreColumnSpec {

    public static Specification<StoreColumn> hasDescription(String col_description){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("col_description"),"%"+col_description+"%");
    }
}
