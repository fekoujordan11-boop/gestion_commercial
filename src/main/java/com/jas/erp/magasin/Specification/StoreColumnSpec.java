package com.jas.erp.magasin.Specification;

import com.jas.erp.magasin.Entity.StoreColumn;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class StoreColumnSpec {

    public static Specification<StoreColumn> hasDescription(String description){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("description"),"%"+description+"%");
    }
}
